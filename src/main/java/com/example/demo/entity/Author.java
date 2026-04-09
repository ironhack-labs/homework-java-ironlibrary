package com.example.demo.entity;

import jakarta.persistence.*;



@Entity
@Table(name = "authors")
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @OneToOne(mappedBy = "author")
    private Book authorBook;
    @Column(nullable = false,length = 20)
    private String name;
    @Column(unique = true,nullable = false)
    private String email;

    public Integer getId() {
        return id;
    }

    public Book getBook() {
        return authorBook;
    }

    public void setBook(Book authorBook) {
        this.authorBook= authorBook;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public Author(){}
    public Author(Book authorBook, String name, String email) {
        this.authorBook = authorBook;
        this.name = name;
        this.email = email;
    }
}
