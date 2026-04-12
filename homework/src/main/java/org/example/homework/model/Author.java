package org.example.homework.model;
import jakarta.persistence.*;

@Entity
@Table(name="author")
public class Author{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Integer authorId;
    @Column(nullable = false,length=100)
    private String name;
    @Column(nullable = false,length = 100)
    private String email;
    @OneToOne()
    @JoinColumn(name = "book_isbn")
   private Book authorBook;
    public Author(){}
    public Author(String name, String email, Book authorBook){
        this.name=name;
        this.email=email;
        this.authorBook=authorBook;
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

    public Integer getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Integer authorId) {
        this.authorId = authorId;
    }

    public Book getAuthorBook() {
        return authorBook;
    }

    public void setAuthorBook(Book authorBook) {
        this.authorBook = authorBook;
    }
}