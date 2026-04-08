package org.example.homework.DTO.response;


import java.time.LocalDate;

public record IssuedBookResponse(
        String bookTitle,
        String studentName,
        LocalDate returnDate
) {
}
