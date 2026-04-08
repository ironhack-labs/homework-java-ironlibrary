package org.example.homework.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.homework.DTO.request.AddBookRequest;
import org.example.homework.DTO.response.BookResponse;
import org.example.homework.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookResponse> addBook(@RequestBody @Valid AddBookRequest request) {
        BookResponse response = bookService.addBook(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/search/title")
    public ResponseEntity<List<BookResponse>> searchByTitle(@RequestParam String title) {
        List<BookResponse> response = bookService.searchByTitle(title);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search/category")
    public ResponseEntity<List<BookResponse>> searchByCategory(@RequestParam String category) {
        List<BookResponse> response = bookService.searchByCategory(category);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search/author")
    public ResponseEntity<List<BookResponse>> searchByAuthor(@RequestParam String name) {
        List<BookResponse> response = bookService.searchByAuthor(name);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBooksWithAuthors() {
        List<BookResponse> response = bookService.getAllBooksWithAuthors();
        return ResponseEntity.ok(response);
    }
}