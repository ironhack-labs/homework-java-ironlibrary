package org.example.homework.model;

import jakarta.persistence.*;

@Entity
@Table(name="issue")
public class Issue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer issueId;
    @Column(nullable = false)
    private String issueDate;
    @Column(nullable = false)
    private String returnDate;
    @OneToOne()
    private Student issueStudent;
    @OneToOne()
    private Book issueBook;
    public Issue(){}
    public Issue( String issueDate, String returnDate, Book issueBook, Student issueStudent){
        this.issueBook=issueBook;
        this.issueDate=issueDate;
        this.returnDate=returnDate;
        this.issueStudent=issueStudent;
    }
    public void setIssueId(Integer issueId) {
        this.issueId = issueId;
    }
    public Integer getIssueId() {
        return issueId;
    }

    public void setIssueBook(Book issueBook) {
        this.issueBook = issueBook;
    }

    public Book getIssueBook() {
        return issueBook;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public Student getIssueStudent() {
        return issueStudent;
    }

    public void setIssueStudent(Student issueStudent) {
        this.issueStudent = issueStudent;
    }
}
