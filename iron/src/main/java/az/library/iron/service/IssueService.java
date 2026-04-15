package az.library.iron.service;

import java.util.List;

import org.springframework.stereotype.Service;

import az.library.iron.entity.Book;
import az.library.iron.entity.Issue;
import az.library.iron.entity.Student;
import az.library.iron.repository.BookRepository;
import az.library.iron.repository.IssueRepository;
import az.library.iron.repository.StudentRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IssueService {

    private final IssueRepository issueRepository;
    private final BookRepository bookRepository;
    private final StudentRepository studentRepository;

    public Issue issueBook(String isbn, String usn, String issueDate, String returnDate) {

        Book book = bookRepository.findById(isbn)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getQuantity() <= 0) {
            throw new RuntimeException("Book not available");
        }

        Student student = studentRepository.findById(usn)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        book.setQuantity(book.getQuantity() - 1);

        Issue issue = new Issue(issueDate, returnDate, student, book);

        return issueRepository.save(issue);
    }

    public List<Issue> getBooksByUsn(String usn) {
        return issueRepository.findByIssueStudentUsn(usn);
    }
}
