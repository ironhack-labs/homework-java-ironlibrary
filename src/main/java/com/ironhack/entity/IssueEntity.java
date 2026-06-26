package com.ironhack.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "issue")
public class IssueEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "issue_id")
    private Integer issueId;

    @Column(name = "issue_date", nullable = false)
    private String issueDate;

    @Column(name = "return_date", nullable = false)
    private String returnDate;

    @ManyToOne
    @JoinColumn(name = "student_usn", nullable = false)
    private StudentEntity issueStudent;

    @ManyToOne
    @JoinColumn(name = "book_isbn", nullable = false)
    private BookEntity issueBook;

    public IssueEntity() {
    }

    public IssueEntity(String issueDate, String returnDate, StudentEntity issueStudent, BookEntity issueBook) {
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        this.issueStudent = issueStudent;
        this.issueBook = issueBook;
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

    public StudentEntity getIssueStudent() {
        return issueStudent;
    }

    public void setIssueStudent(StudentEntity issueStudent) {
        this.issueStudent = issueStudent;
    }

    public BookEntity getIssueBook() {
        return issueBook;
    }

    public void setIssueBook(BookEntity issueBook) {
        this.issueBook = issueBook;
    }
}
