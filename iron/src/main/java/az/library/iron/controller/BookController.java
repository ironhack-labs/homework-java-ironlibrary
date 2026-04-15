package az.library.iron.controller;

import java.util.List;

import org.springframework.stereotype.Controller;

import az.library.iron.dto.bookDto.addNewBookDTO;
import az.library.iron.entity.Author;
import az.library.iron.entity.Book;
import az.library.iron.service.BookService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    @GetMapping("/title")
    public List<Book> searchByTitle(@RequestParam String title) {
        return bookService.searchByTitle(title);
    }

    @GetMapping("/category")
    public List<Book> searchByCategory(@RequestParam String category) {
        return bookService.searchByCategory(category);
    }

    @GetMapping("/author")
    public List<Author> searchByAuthor(@RequestParam String name) {
        return bookService.searchByAuthor(name);
    }

    @GetMapping
    public List<Book> getAll() {
        return bookService.getAllBooks();
    }
}