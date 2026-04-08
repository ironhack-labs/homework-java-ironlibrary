package org.example.homework.DTO.response;

public record BookResponse(
        String isbn,
        String title,
        String category,
        Integer quantity,
        String authorName,
        String authorEmail
) {
}
