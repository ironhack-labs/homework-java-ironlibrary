package org.example.lab.service;

import org.example.lab.dto.request.IssueBookRequest;
import org.example.lab.dto.response.IssueResponse;
import org.example.lab.dto.response.StudentIssuedBookResponse;
import org.example.lab.mapper.BookMapper;
import org.example.lab.mapper.IssueMapper;
import org.example.lab.model.Book;
import org.example.lab.model.Issue;
import org.example.lab.model.Student;
import org.example.lab.repository.BookRepository;
import org.example.lab.repository.IssueRepository;
import org.example.lab.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class IssueService {
    private final IssueRepository issueRepository;
    private final StudentRepository studentRepository;
    private final BookRepository bookRepository;


    public IssueService(IssueRepository issueRepository, StudentRepository studentRepository, BookRepository bookRepository) {
        this.issueRepository = issueRepository;
        this.studentRepository = studentRepository;
        this.bookRepository = bookRepository;
    }



    public IssueResponse issueBook(IssueBookRequest request){
        Book book = bookRepository.findById(request.getIsbn())
                .orElseThrow(() -> new RuntimeException("Book not found"));
        Student student = studentRepository.findByUsn(request.getUsn()).orElseGet(() -> {
            Student student1 = new Student();
            student1.setUsn(request.getUsn());
            student1.setName(request.getStudentName());
            return studentRepository.save(student1);
        });
        if (book.getQuantity() <= 0) {
            throw new RuntimeException("Book is out of stock");
        }
        Issue issue = new Issue();
        issue.setIssueStudent(student);
        issue.setIssueBook(book);

        LocalDate issueDate = LocalDate.now();
        LocalDate returnDate = issueDate.plusDays(7);

        issue.setIssueDate(issueDate.toString());
        issue.setReturnDate(returnDate.toString());

        issueRepository.save(issue);

        book.setQuantity(book.getQuantity() - 1);
        bookRepository.save(book);

        return IssueMapper.toIssueResponse(issue);
    }


    public List<StudentIssuedBookResponse> getBooksByUsn(String usn) {
        List<Issue> issues = issueRepository.findByIssueStudentUsn(usn);

        List<StudentIssuedBookResponse> responses = new ArrayList<>();

        for (Issue issue : issues) {
            responses.add(IssueMapper.toStudentIssuedBookResponse(issue));
        }

        return responses;
    }
}
