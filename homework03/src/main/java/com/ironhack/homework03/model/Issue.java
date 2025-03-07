package com.ironhack.homework03.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Issue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer issueId;
    private Date issueDate;
    private Date returnDate;

    @OneToOne
    @JoinColumn(name = "student_id", unique = true)
    private Student issuestudent;

    @OneToOne
    @JoinColumn(name = "book_id", unique = true)
    private Book issuebook;
}