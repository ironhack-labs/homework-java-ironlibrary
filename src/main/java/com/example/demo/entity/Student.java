package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @Column(nullable = false,updatable = false)
    private String usn;
    @Column(nullable = false,length = 25)
    private String name;
    @OneToOne(mappedBy = "student")
    private Issue issue;
    @OneToOne(mappedBy = "student")
    private Book book;

    public void setName(String name) {
        this.name = name;
    }

    public String getUsn() {
        return usn;
    }

    public String getName() {
        return name;
    }
    public Student(){}

    public Issue getIssue() {
        return issue;
    }

    public void setIssue(Issue issue) {
        this.issue = issue;
    }

    public Student(String usn, String name, Issue issue) {
        this.usn = usn;
        this.name = name;
        this.issue=issue;
    }
}
