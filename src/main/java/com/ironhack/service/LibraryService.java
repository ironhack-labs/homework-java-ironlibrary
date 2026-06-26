package com.ironhack.service;

import com.ironhack.dto.request.AddBookRequest;
import com.ironhack.dto.request.IssueBookRequest;
import com.ironhack.dto.response.BookResponse;
import com.ironhack.dto.response.IssueResponse;
import com.ironhack.entity.AuthorEntity;
import com.ironhack.entity.BookEntity;
import com.ironhack.entity.IssueEntity;
import com.ironhack.entity.StudentEntity;
import com.ironhack.exception.DuplicateResourceException;
import com.ironhack.exception.InsufficientQuantityException;
import com.ironhack.exception.InvalidInputException;
import com.ironhack.exception.ResourceNotFoundException;
import com.ironhack.mapper.LibraryMapper;
import com.ironhack.repository.AuthorRepository;
import com.ironhack.repository.BookRepository;
import com.ironhack.repository.IssueRepository;
import com.ironhack.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class LibraryService {

    private static final int LOAN_PERIOD_DAYS = 7;

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final StudentRepository studentRepository;
    private final IssueRepository issueRepository;
    private final LibraryMapper libraryMapper;

    public LibraryService(BookRepository bookRepository,
                          AuthorRepository authorRepository,
                          StudentRepository studentRepository,
                          IssueRepository issueRepository,
                          LibraryMapper libraryMapper) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.studentRepository = studentRepository;
        this.issueRepository = issueRepository;
        this.libraryMapper = libraryMapper;
    }

    @Transactional
    public void addBook(AddBookRequest request) {
        validateAddBookRequest(request);

        if (bookRepository.existsById(request.getIsbn())) {
            throw new DuplicateResourceException("A book with ISBN " + request.getIsbn() + " already exists.");
        }

        BookEntity book = new BookEntity(
                request.getIsbn().trim(),
                request.getTitle().trim(),
                request.getCategory().trim(),
                request.getQuantity()
        );
        bookRepository.save(book);

        AuthorEntity author = new AuthorEntity(
                request.getAuthorName().trim(),
                request.getAuthorEmail().trim(),
                book
        );
        authorRepository.save(author);
    }

    public List<BookResponse> searchBooksByTitle(String title) {
        validateSearchInput(title, "title");
        List<BookEntity> books = bookRepository.findByTitleIgnoreCase(title.trim());
        return mapBooksToResponses(books);
    }

    public List<BookResponse> searchBooksByCategory(String category) {
        validateSearchInput(category, "category");
        List<BookEntity> books = bookRepository.findByCategoryIgnoreCase(category.trim());
        return mapBooksToResponses(books);
    }

    public List<BookResponse> searchBooksByAuthor(String authorName) {
        validateSearchInput(authorName, "author name");
        List<AuthorEntity> authors = authorRepository.findByNameIgnoreCase(authorName.trim());
        if (authors.isEmpty()) {
            throw new ResourceNotFoundException("No books found for author: " + authorName);
        }

        List<BookResponse> responses = new ArrayList<>();
        for (AuthorEntity author : authors) {
            responses.add(libraryMapper.toBookResponse(author.getAuthorBook()));
        }
        return responses;
    }

    public List<BookResponse> listAllBooksWithAuthors() {
        List<AuthorEntity> authors = authorRepository.findAll();
        if (authors.isEmpty()) {
            throw new ResourceNotFoundException("No books available in the library.");
        }

        List<BookResponse> responses = new ArrayList<>();
        for (AuthorEntity author : authors) {
            responses.add(libraryMapper.toBookResponse(author.getAuthorBook(), author));
        }
        return responses;
    }

    @Transactional
    public IssueResponse issueBookToStudent(IssueBookRequest request) {
        validateIssueBookRequest(request);

        BookEntity book = bookRepository.findById(request.getBookIsbn().trim())
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ISBN: " + request.getBookIsbn()));

        if (book.getQuantity() <= 0) {
            throw new InsufficientQuantityException("No copies available for book: " + book.getTitle());
        }

        StudentEntity student = studentRepository.findById(request.getUsn().trim())
                .orElseGet(() -> studentRepository.save(
                        new StudentEntity(request.getUsn().trim(), request.getStudentName().trim())
                ));

        if (!student.getName().equalsIgnoreCase(request.getStudentName().trim())) {
            student.setName(request.getStudentName().trim());
            studentRepository.save(student);
        }

        Date issueDate = new Date();
        Date returnDate = calculateReturnDate(issueDate);

        IssueEntity issue = new IssueEntity(
                issueDate.toString(),
                formatReturnDateForStorage(returnDate),
                student,
                book
        );
        issueRepository.save(issue);

        book.setQuantity(book.getQuantity() - 1);
        bookRepository.save(book);

        return new IssueResponse("Book issued. Return date : " + returnDate);
    }

    public List<IssueResponse> listBooksByUsn(String usn) {
        validateSearchInput(usn, "USN");

        if (!studentRepository.existsById(usn.trim())) {
            throw new ResourceNotFoundException("No student found with USN: " + usn);
        }

        List<IssueEntity> issues = issueRepository.findByIssueStudentUsn(usn.trim());
        if (issues.isEmpty()) {
            throw new ResourceNotFoundException("No books issued to student with USN: " + usn);
        }

        return issues.stream().map(libraryMapper::toIssueResponse).toList();
    }

    public List<IssueResponse> listBooksDueToday() {
        String todayPrefix = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
        List<IssueEntity> issues = issueRepository.findByReturnDateStartingWith(todayPrefix);

        if (issues.isEmpty()) {
            throw new ResourceNotFoundException("No books are due for return today.");
        }

        return issues.stream().map(libraryMapper::toIssueResponse).toList();
    }

    public Date calculateReturnDate(Date issueDate) {
        LocalDateTime issueDateTime = issueDate.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
        LocalDateTime returnDateTime = issueDateTime.plusDays(LOAN_PERIOD_DAYS);
        return Date.from(returnDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    public String formatReturnDateForStorage(Date returnDate) {
        LocalDateTime returnDateTime = returnDate.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
        return returnDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS"));
    }

    private List<BookResponse> mapBooksToResponses(List<BookEntity> books) {
        if (books.isEmpty()) {
            throw new ResourceNotFoundException("No books found matching your search.");
        }
        return books.stream().map(libraryMapper::toBookResponse).toList();
    }

    private void validateAddBookRequest(AddBookRequest request) {
        if (request == null) {
            throw new InvalidInputException("Book details cannot be empty.");
        }
        validateSearchInput(request.getIsbn(), "ISBN");
        validateSearchInput(request.getTitle(), "title");
        validateSearchInput(request.getCategory(), "category");
        validateSearchInput(request.getAuthorName(), "author name");
        validateSearchInput(request.getAuthorEmail(), "author email");
        if (request.getQuantity() == null || request.getQuantity() <= 0) {
            throw new InvalidInputException("Number of books must be greater than zero.");
        }
    }

    private void validateIssueBookRequest(IssueBookRequest request) {
        if (request == null) {
            throw new InvalidInputException("Issue details cannot be empty.");
        }
        validateSearchInput(request.getUsn(), "USN");
        validateSearchInput(request.getStudentName(), "student name");
        validateSearchInput(request.getBookIsbn(), "book ISBN");
    }

    private void validateSearchInput(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException("Invalid " + fieldName + ". Please enter a valid value.");
        }
    }
}
