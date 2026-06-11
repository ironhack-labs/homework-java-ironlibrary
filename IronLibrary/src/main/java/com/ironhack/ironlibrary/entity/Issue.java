package com.ironhack.ironlibrary.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "issues")
public class Issue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "issue_id")
    private Long issueId;
    @Column(name = "issue_date")
    private String issueDate;
    @Column(name = "return_date")
    private String returnDate;

    @JoinColumn(name = "issue_student")
    @OneToOne
    private Student issueStudent;

    @JoinColumn(name = "issue_book")
    @OneToOne
    private Book issueBook;

    public Issue(String issueDate, String returnDate, Student issueStudent, Book issueBook) {
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        this.issueStudent = issueStudent;
        this.issueBook = issueBook;
    }

    public Issue() {
    }
}