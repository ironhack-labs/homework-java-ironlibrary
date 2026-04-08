package org.example.homework.DTO.request;

import jakarta.validation.constraints.NotBlank;

public record IssueBookRequest(
        @NotBlank String usn,
        @NotBlank String studentName,
        @NotBlank String bookIsbn
) {
}