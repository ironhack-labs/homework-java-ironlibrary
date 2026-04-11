package com.ironhack.ironlibrary.service;

import com.ironhack.ironlibrary.entity.Author;
import com.ironhack.ironlibrary.entity.Book;
import com.ironhack.ironlibrary.entity.Issue;
import com.ironhack.ironlibrary.entity.Student;
import com.ironhack.ironlibrary.repository.AuthorRepository;
import com.ironhack.ironlibrary.repository.BookRepository;
import com.ironhack.ironlibrary.repository.IssueRepository;
import com.ironhack.ironlibrary.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LibraryServiceImpl implements LibraryService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final StudentRepository studentRepository;
    private final IssueRepository issueRepository;

    public LibraryServiceImpl(BookRepository bookRepository,
                              AuthorRepository authorRepository,
                              StudentRepository studentRepository,
                              IssueRepository issueRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.studentRepository = studentRepository;
        this.issueRepository = issueRepository;
    }

    @Override
    public void addBook(String isbn, String title, String category, String authorName, String authorEmail, int quantity) {
        Book book = new Book(category,isbn, quantity , title);
        bookRepository.save(book);

        Author author = new Author(authorName, authorEmail, book);
        authorRepository.save(author);
    }

    @Override
    public List<Book> searchBookByTitle(String title) {
        return bookRepository.findByTitleIgnoreCase(title);
    }

    @Override
    public List<Book> searchBookByCategory(String category) {
        return bookRepository.findByCategoryIgnoreCase(category);
    }

    @Override
    public List<Author> searchBookByAuthor(String authorName) {
        return authorRepository.findByNameIgnoreCase(authorName);
    }

    @Override
    public List<Author> listAllBooksWithAuthors() {
        return authorRepository.findAll();
    }

    @Override
    public Issue issueBookToStudent(String usn, String studentName, String isbn) {
        Book book = bookRepository.findById(isbn)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getQuantity() <= 0) {
            throw new RuntimeException("Book is out of stock");
        }

        Student student = studentRepository.findById(usn)
                .orElseGet(() -> studentRepository.save(new Student(usn, studentName)));

        String issueDate = LocalDate.now().toString();
        String returnDate = LocalDate.now().plusDays(7).toString();

        Issue issue = new Issue(issueDate, returnDate, student, book);
        issueRepository.save(issue);

        book.setQuantity(book.getQuantity() - 1);
        bookRepository.save(book);

        return issue;
    }

    @Override
    public List<Issue> listBooksByUsn(String usn) {
        return issueRepository.findByIssueStudentUsn(usn);
    }
}