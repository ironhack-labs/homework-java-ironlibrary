package entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int issueId;

    private LocalDate issueDate;
    private LocalDate returnDate;

    @OneToOne
    @JoinColumn(name = "student_usn", unique = true)
    private Student issueStudent;

    @OneToOne
    @JoinColumn(name = "book_isbn", unique = true)
    private Book issueBook;

    public Issue() {}

    public Issue(LocalDate issueDate, LocalDate returnDate, Student student, Book book) {
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        this.issueStudent = student;
        this.issueBook = book;
    }

    public int getIssueId() {
        return issueId;
    }

    public void setIssueId(int issueId) {
        this.issueId = issueId;
    }

    public Book getIssueBook() {
        return issueBook;
    }

    public void setIssueBook(Book issueBook) {
        this.issueBook = issueBook;
    }

    public Student getIssueStudent() {
        return issueStudent;
    }

    public void setIssueStudent(Student issueStudent) {
        this.issueStudent = issueStudent;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }
}
