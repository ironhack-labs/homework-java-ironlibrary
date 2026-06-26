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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LibraryServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private IssueRepository issueRepository;

    @Mock
    private LibraryMapper libraryMapper;

    @InjectMocks
    private LibraryService libraryService;

    private BookEntity sampleBook;
    private AuthorEntity sampleAuthor;
    private StudentEntity sampleStudent;

    @BeforeEach
    void setUp() {
        sampleBook = new BookEntity("978-3-16-148410-0", "The Notebook", "Romance", 4);
        sampleAuthor = new AuthorEntity("Nicholas Sparks", "nicholassparks@gmail.com", sampleBook);
        sampleStudent = new StudentEntity("09003688800", "John Doe");
    }

    @Test
    void addBook_shouldPersistBookAndAuthor() {
        AddBookRequest request = new AddBookRequest(
                "978-3-16-148410-0",
                "The Notebook",
                "Romance",
                "Nicholas Sparks",
                "nicholassparks@gmail.com",
                4
        );

        when(bookRepository.existsById("978-3-16-148410-0")).thenReturn(false);

        libraryService.addBook(request);

        verify(bookRepository).save(any(BookEntity.class));
        verify(authorRepository).save(any(AuthorEntity.class));
    }

    @Test
    void addBook_shouldThrowWhenIsbnAlreadyExists() {
        AddBookRequest request = new AddBookRequest(
                "978-3-16-148410-0",
                "The Notebook",
                "Romance",
                "Nicholas Sparks",
                "nicholassparks@gmail.com",
                4
        );

        when(bookRepository.existsById("978-3-16-148410-0")).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> libraryService.addBook(request));
        verify(bookRepository, never()).save(any());
    }

    @Test
    void addBook_shouldThrowWhenQuantityIsInvalid() {
        AddBookRequest request = new AddBookRequest(
                "978-3-16-148410-0",
                "The Notebook",
                "Romance",
                "Nicholas Sparks",
                "nicholassparks@gmail.com",
                0
        );

        assertThrows(InvalidInputException.class, () -> libraryService.addBook(request));
    }

    @Test
    void searchBooksByTitle_shouldReturnMatchingBooks() {
        when(bookRepository.findByTitleIgnoreCase("The Notebook")).thenReturn(List.of(sampleBook));
        when(libraryMapper.toBookResponse(sampleBook))
                .thenReturn(new BookResponse("978-3-16-148410-0", "The Notebook", "Romance", 4));

        List<BookResponse> results = libraryService.searchBooksByTitle("The Notebook");

        assertEquals(1, results.size());
        assertEquals("The Notebook", results.get(0).getTitle());
    }

    @Test
    void searchBooksByTitle_shouldThrowWhenNoBooksFound() {
        when(bookRepository.findByTitleIgnoreCase("Unknown")).thenReturn(List.of());

        assertThrows(ResourceNotFoundException.class, () -> libraryService.searchBooksByTitle("Unknown"));
    }

    @Test
    void searchBooksByCategory_shouldReturnMatchingBooks() {
        when(bookRepository.findByCategoryIgnoreCase("Romance")).thenReturn(List.of(sampleBook));
        when(libraryMapper.toBookResponse(sampleBook))
                .thenReturn(new BookResponse("978-3-16-148410-0", "The Notebook", "Romance", 4));

        List<BookResponse> results = libraryService.searchBooksByCategory("Romance");

        assertEquals(1, results.size());
        assertEquals("Romance", results.get(0).getCategory());
    }

    @Test
    void searchBooksByAuthor_shouldReturnBooksForAuthor() {
        when(authorRepository.findByNameIgnoreCase("Nicholas Sparks")).thenReturn(List.of(sampleAuthor));
        when(libraryMapper.toBookResponse(sampleBook))
                .thenReturn(new BookResponse("978-3-16-148410-0", "The Notebook", "Romance", 4));

        List<BookResponse> results = libraryService.searchBooksByAuthor("Nicholas Sparks");

        assertEquals(1, results.size());
    }

    @Test
    void listAllBooksWithAuthors_shouldReturnBooksWithAuthorDetails() {
        when(authorRepository.findAll()).thenReturn(List.of(sampleAuthor));
        when(libraryMapper.toBookResponse(sampleBook, sampleAuthor))
                .thenReturn(new BookResponse(
                        "978-3-16-148410-0",
                        "The Notebook",
                        "Romance",
                        4,
                        "Nicholas Sparks",
                        "nicholassparks@gmail.com"
                ));

        List<BookResponse> results = libraryService.listAllBooksWithAuthors();

        assertEquals(1, results.size());
        assertEquals("Nicholas Sparks", results.get(0).getAuthorName());
    }

    @Test
    void issueBookToStudent_shouldCreateIssueAndDecreaseQuantity() {
        IssueBookRequest request = new IssueBookRequest("09003688800", "John Doe", "978-3-16-148410-0");

        when(bookRepository.findById("978-3-16-148410-0")).thenReturn(Optional.of(sampleBook));
        when(studentRepository.findById("09003688800")).thenReturn(Optional.empty());
        when(studentRepository.save(any(StudentEntity.class))).thenReturn(sampleStudent);

        IssueResponse response = libraryService.issueBookToStudent(request);

        assertNotNull(response.getIssueReturnMessage());
        assertTrue(response.getIssueReturnMessage().startsWith("Book issued. Return date :"));
        verify(issueRepository).save(any(IssueEntity.class));
        verify(bookRepository).save(sampleBook);
        assertEquals(3, sampleBook.getQuantity());
    }

    @Test
    void issueBookToStudent_shouldThrowWhenBookNotFound() {
        IssueBookRequest request = new IssueBookRequest("09003688800", "John Doe", "missing-isbn");

        when(bookRepository.findById("missing-isbn")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> libraryService.issueBookToStudent(request));
    }

    @Test
    void issueBookToStudent_shouldThrowWhenNoCopiesAvailable() {
        sampleBook.setQuantity(0);
        IssueBookRequest request = new IssueBookRequest("09003688800", "John Doe", "978-3-16-148410-0");

        when(bookRepository.findById("978-3-16-148410-0")).thenReturn(Optional.of(sampleBook));

        assertThrows(InsufficientQuantityException.class, () -> libraryService.issueBookToStudent(request));
    }

    @Test
    void listBooksByUsn_shouldReturnIssuedBooks() {
        IssueEntity issue = new IssueEntity(
                "Mon Aug 01 19:45:40 EEST 2022",
                "2022-08-01 16:45:40.636000",
                sampleStudent,
                sampleBook
        );

        when(studentRepository.existsById("09003688800")).thenReturn(true);
        when(issueRepository.findByIssueStudentUsn("09003688800")).thenReturn(List.of(issue));
        when(libraryMapper.toIssueResponse(issue))
                .thenReturn(new IssueResponse("Da Vinci Code", "John Doe", "2022-08-01 16:45:40.636000"));

        List<IssueResponse> results = libraryService.listBooksByUsn("09003688800");

        assertEquals(1, results.size());
        assertEquals("John Doe", results.get(0).getStudentName());
    }

    @Test
    void listBooksByUsn_shouldThrowWhenStudentNotFound() {
        when(studentRepository.existsById("000")).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> libraryService.listBooksByUsn("000"));
    }

    @Test
    void calculateReturnDate_shouldBeSevenDaysAfterIssueDate() {
        Date issueDate = new Date(122, 7, 1, 19, 45, 40);

        Date returnDate = libraryService.calculateReturnDate(issueDate);

        assertTrue(returnDate.after(issueDate));
    }

    @Test
    void formatReturnDateForStorage_shouldUseExpectedPattern() {
        Date returnDate = new Date(122, 7, 8, 16, 45, 40);

        String formatted = libraryService.formatReturnDateForStorage(returnDate);

        assertTrue(formatted.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}\\.\\d{6}"));
    }
}
