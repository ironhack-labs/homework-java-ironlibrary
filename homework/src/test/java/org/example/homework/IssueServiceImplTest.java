package org.example.homework;

import org.example.homework.DTO.request.IssueBookRequest;
import org.example.homework.DTO.response.IssueResponse;
import org.example.homework.DTO.response.IssuedBookResponse;
import org.example.homework.entity.Book;
import org.example.homework.entity.Issue;
import org.example.homework.entity.Student;
import org.example.homework.exceptions.InsufficientQuantityException;
import org.example.homework.exceptions.ResourceNotFoundException;
import org.example.homework.repository.BookRepository;
import org.example.homework.repository.IssueRepository;
import org.example.homework.repository.StudentRepository;
import org.example.homework.service.impl.IssueServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class IssueServiceImplTest {

    @Mock
    private IssueRepository issueRepository;
    @Mock
    private StudentRepository studentRepository;
    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private IssueServiceImpl issueService;

    private Book sharedBook;
    private Student sharedStudent;
    private Issue sharedIssue;
    private IssueBookRequest sharedRequest;

    @BeforeEach
    void setUp() {
        sharedBook = new Book();
        sharedBook.setIsbn("978-0132350884");
        sharedBook.setTitle("Clean Code");
        sharedBook.setQuantity(10);

        sharedStudent = new Student();
        sharedStudent.setUsn("2024MS01");
        sharedStudent.setName("Ali Aliyev");

        sharedRequest = new IssueBookRequest("2024MS01", "Ali Aliyev", "978-0132350884");

        sharedIssue = new Issue();
        sharedIssue.setIssueId(1);
        sharedIssue.setIssueDate(LocalDate.now());
        sharedIssue.setReturnDate(LocalDate.now().plusDays(7));
        sharedIssue.setIssueBook(sharedBook);
        sharedIssue.setIssueStudent(sharedStudent);
    }

    @Test
    @DisplayName("GIVEN valid request WHEN issueBook THEN return success response and decrement quantity")
    void issueBook_ShouldReturnSuccessResponse() {
        given(bookRepository.findById(sharedRequest.bookIsbn())).willReturn(Optional.of(sharedBook));
        given(studentRepository.findById(sharedRequest.usn())).willReturn(Optional.of(sharedStudent));
        given(issueRepository.save(any(Issue.class))).willReturn(sharedIssue);

        IssueResponse response = issueService.issueBook(sharedRequest);

        assertNotNull(response);
        assertEquals(9, sharedBook.getQuantity());
        assertEquals(sharedIssue.getIssueId(), response.issueId());
        assertEquals(sharedStudent.getUsn(), response.studentUsn());

        verify(bookRepository).save(sharedBook);
        verify(issueRepository).save(any(Issue.class));
    }

    @Test
    @DisplayName("GIVEN book out of stock WHEN issueBook THEN throw InsufficientQuantityException")
    void issueBook_WhenOutOfStock_ShouldThrowException() {
        sharedBook.setQuantity(0);
        given(bookRepository.findById(sharedRequest.bookIsbn())).willReturn(Optional.of(sharedBook));

        assertThrows(InsufficientQuantityException.class, () -> issueService.issueBook(sharedRequest));

        verify(issueRepository, never()).save(any());
        verify(bookRepository, never()).save(sharedBook);
    }

    @Test
    @DisplayName("GIVEN student not exists WHEN issueBook THEN create new student and issue")
    void issueBook_WhenStudentNotFound_ShouldCreateNewStudent() {
        given(bookRepository.findById(sharedRequest.bookIsbn())).willReturn(Optional.of(sharedBook));
        given(studentRepository.findById(sharedRequest.usn())).willReturn(Optional.empty());
        given(studentRepository.save(any(Student.class))).willReturn(sharedStudent);
        given(issueRepository.save(any(Issue.class))).willReturn(sharedIssue);

        issueService.issueBook(sharedRequest);

        verify(studentRepository).save(any(Student.class));
        verify(issueRepository).save(any(Issue.class));
    }

    @Test
    @DisplayName("GİVEN existing USN WHEN getBooksByUsn THEN return list of issued books")
    void getBooksByUsn_ShouldReturnList() {
        given(studentRepository.existsById("2024MS01")).willReturn(true);
        given(issueRepository.findByIssueStudentUsn("2024MS01")).willReturn(List.of(sharedIssue));

        List<IssuedBookResponse> results = issueService.getBooksByUsn("2024MS01");

        assertFalse(results.isEmpty());
        assertEquals(sharedBook.getTitle(), results.get(0).bookTitle());
        assertEquals(sharedStudent.getName(), results.get(0).studentName());
    }

    @Test
    @DisplayName("GİVEN invalid USN WHEN getBooksByUsn THEN throw ResourceNotFoundException")
    void getBooksByUsn_WhenStudentNotFound_ShouldThrowException() {
        given(studentRepository.existsById("invalid-usn")).willReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> issueService.getBooksByUsn("invalid-usn"));
        verify(issueRepository, never()).findByIssueStudentUsn(anyString());
    }
}