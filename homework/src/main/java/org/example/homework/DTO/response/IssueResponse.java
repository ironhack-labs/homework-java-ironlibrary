package org.example.homework.DTO.response;


import java.time.LocalDate;

public record IssueResponse(
        Integer issueId,
        String studentUsn,
        String studentName,
        String bookIsbn,
        String bookTitle,
        LocalDate issueDate,
        LocalDate returnDate
) {
}