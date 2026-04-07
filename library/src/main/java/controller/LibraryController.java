package controller;

import entity.Book;
import entity.Issue;
import entity.Author;
import org.springframework.web.bind.annotation.*;
import service.LibraryService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/library")
public class LibraryController {

    private final LibraryService service;

    public LibraryController(LibraryService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public String addBook(@RequestBody Book book,
                          @RequestParam String authorName,
                          @RequestParam String email) {

        service.addBook(book, authorName, email);
        return "Book added";
    }

    @GetMapping("/title")
    public List<Book> byTitle(@RequestParam String title) {
        return service.searchByTitle(title);
    }

    @GetMapping("/category")
    public List<Book> byCategory(@RequestParam String category) {
        return service.searchByCategory(category);
    }

    @GetMapping("/author")
    public List<Author> byAuthor(@RequestParam String name) {
        return service.searchByAuthor(name);
    }

    @PostMapping("/issue")
    public LocalDate issue(@RequestParam String usn,
                           @RequestParam String name,
                           @RequestParam String isbn) {

        return service.issueBook(usn, name, isbn);
    }

    @GetMapping("/student/{usn}")
    public List<Issue> getByUsn(@PathVariable String usn) {
        return service.getBooksByUsn(usn);
    }
}