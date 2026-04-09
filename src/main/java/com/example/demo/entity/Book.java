package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {
        @Id
        @Column(nullable = false,updatable = false)
        private String isbn;
        @Column(nullable = false,length = 30)
        private String title;
        @Column(nullable = false,length = 20)
        private String category;
        @Column(nullable = false)
        private Integer quantity;
        @OneToOne(cascade = CascadeType.ALL)
        @JoinColumn(name = "author_id")
        private Author author;
        @OneToOne(cascade = CascadeType.ALL)
        @JoinColumn(name ="issue_id")
        private Issue issue;
        @OneToOne(cascade = CascadeType.ALL)
        @JoinColumn(name = "student_id")
        private Student student;

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Issue getIssue() {
        return issue;
    }

    public void setIssue(Issue issue) {
        this.issue = issue;
    }

    public Book(){}

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public Book(String isbn, String title, String category, Integer quantity,Author author,Issue issue,Student student) {
        this.isbn = isbn;
        this.title = title;
        this.category = category;
        this.quantity = quantity;
        this.author=author;
        this.issue=issue;
        this.student=student;
    }
}
