package org.example.lab.model;

import jakarta.persistence.*;

@Entity
public class Issue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer issueId;

    private String issueDate;
    private String returnDate;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "book_isbn")
    private Book issueBook;

    @OneToOne
    @JoinColumn(name = "student_usn")
    private Student issueStudent;

    public Issue() {
    }

    public Issue(String issueDate, String returnDate, Book issueBook, Student issueStudent, Integer issueId) {
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        this.issueBook = issueBook;
        this.issueStudent = issueStudent;
        this.issueId = issueId;
    }

    public Integer getIssueId() {
        return issueId;
    }

    public void setIssueId(Integer issueId) {
        this.issueId = issueId;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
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
}
