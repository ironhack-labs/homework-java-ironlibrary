package org.example.homework.service.impl;

import lombok.RequiredArgsConstructor;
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
import org.example.homework.service.IssueService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class IssueServiceImpl implements IssueService {

    private final IssueRepository issueRepository;
    private final StudentRepository studentRepository;
    private final BookRepository bookRepository;

    @Override
    public IssueResponse issueBook(IssueBookRequest request) {
        Book book = bookRepository.findById(request.bookIsbn())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Book not found with isbn: " + request.bookIsbn()
                ));

        if (book.getQuantity() == null || book.getQuantity() <= 0) {
            throw new InsufficientQuantityException(
                    "Book is out of stock for isbn: " + request.bookIsbn()
            );
        }

        Student student = studentRepository.findById(request.usn())
                .orElseGet(() -> {
                    Student newStudent = new Student();
                    newStudent.setUsn(request.usn());
                    newStudent.setName(request.studentName());
                    return studentRepository.save(newStudent);
                });

        LocalDate issueDate = LocalDate.now();
        LocalDate returnDate = issueDate.plusDays(7);

        Issue issue = new Issue();
        issue.setIssueDate(issueDate);
        issue.setReturnDate(returnDate);
        issue.setIssueStudent(student);
        issue.setIssueBook(book);

        Issue savedIssue = issueRepository.save(issue);

        book.setQuantity(book.getQuantity() - 1);
        bookRepository.save(book);

        return new IssueResponse(
                savedIssue.getIssueId(),
                student.getUsn(),
                student.getName(),
                book.getIsbn(),
                book.getTitle(),
                savedIssue.getIssueDate(),
                savedIssue.getReturnDate()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<IssuedBookResponse> getBooksByUsn(String usn) {
        if (!studentRepository.existsById(usn)) {
            throw new ResourceNotFoundException("Student not found with usn: " + usn);
        }

        return issueRepository.findByIssueStudentUsn(usn)
                .stream()
                .map(issue -> new IssuedBookResponse(
                        issue.getIssueBook().getTitle(),
                        issue.getIssueStudent().getName(),
                        issue.getReturnDate()
                ))
                .toList();
    }
}
