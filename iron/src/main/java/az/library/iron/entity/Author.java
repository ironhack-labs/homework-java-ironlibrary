package az.library.iron.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "authors")
@Getter
@Setter
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long authorId;  

    private String name;

    @Column(unique = true, nullable = false)
    @Email
    @NotBlank
    private String email;


    //owning side 
    @OneToOne
    @JoinColumn(name = "book_isbn", referencedColumnName = "isbn")
    private Book authorBook;


    public Author(String name, @Email @NotBlank String email, Book authorBook) {
        this.name = name;
        this.email = email;
        this.authorBook = authorBook;
    }



    
}
