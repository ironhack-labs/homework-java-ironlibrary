package az.library.iron.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "books")
@Getter
@Setter
public class Book {


    @Id
    @NotBlank(message = "isbn is required")
    private String isbn;

    @NotBlank(message = "title is required")
    private String title;

    private String category;
    private int quantity;
    private String description;

    // inverse side 
    @OneToOne(mappedBy = "author_book")
    @JoinColumn
    private Author author;


    @OneToOne(mappedBy = "issue_book")
    @JoinColumn
    private Issue issues;


    public Book(String isbn, String title, String category, int quantity) {
        this.isbn = isbn;
        this.title = title;
        this.category = category;
        this.quantity = quantity;
    }


    public Book(@NotBlank(message = "isbn is required") String isbn, @NotBlank(message = "title is required") String title) {
        this.isbn = isbn;
        this.title = title;
    }

    



}
