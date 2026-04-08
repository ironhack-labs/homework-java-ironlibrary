package org.example.homework.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "issues")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer issueId;

    @Column(nullable = false)
    private LocalDate issueDate;

    @Column(nullable = false)
    private LocalDate returnDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "student_usn", referencedColumnName = "usn")
    private Student issueStudent;

    @ManyToOne(optional = false)
    @JoinColumn(name = "book_isbn", referencedColumnName = "isbn")
    private Book issueBook;
}
