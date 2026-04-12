package org.example.homework.model;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

@Entity
@Table(name="book")
public class Book {
    @Id
    @Column(unique = true,nullable = false)
    private String isbn;
    @Column(nullable = false, length=100)
    private String title;
    @Column(nullable = false, length=100)
    private String category;
    @Column(nullable = false)
    private Integer quantity;
    public Book(String isbn, String title,String category, Integer quantity){
        this.title=title;
        this.category=category;
        this.quantity=quantity;
        this.isbn=isbn;
    }
    public Book(){}
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
