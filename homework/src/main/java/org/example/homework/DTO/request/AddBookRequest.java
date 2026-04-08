package org.example.homework.DTO.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AddBookRequest(
        @NotBlank String isbn,
        @NotBlank String title,
        @NotBlank String category,
        @NotNull @Min(1) Integer quantity,
        @NotBlank String authorName,
        @NotBlank @Email String authorEmail
) {
}
