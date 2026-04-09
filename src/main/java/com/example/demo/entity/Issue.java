package com.example.demo.entity;

import jakarta.persistence.*;



@Entity
@Table(name = "issues")
public class Issue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String issueDate;
    @Column(nullable = false)
    private String returnDate;
    @OneToOne(mappedBy = "issue")
    private Book issueBook;
    @OneToOne(cascade = CascadeType.ALL)
    private Student issueStudent;

    public Student getIssueStudent() {
        return issueStudent;
    }

    public void setIssueStudent(Student issueStudent) {
        this.issueStudent = issueStudent;
    }


    public Issue(){}
    public Issue(String issueDate, String returnDate, Book issueBook,Student issueStudent) {
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        this.issueBook = issueBook;
        this.issueStudent=issueStudent;
    }

    public Integer getId() {
        return id;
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
}
