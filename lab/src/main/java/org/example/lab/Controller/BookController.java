package org.example.lab.Controller;

import org.example.lab.dto.request.AddBookRequest;
import org.example.lab.dto.response.BookResponse;
import org.example.lab.dto.response.BookWithAuthorResponse;
import org.example.lab.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public BookResponse addBook(@RequestBody AddBookRequest request) {
        return bookService.addBook(request);
    }

    @GetMapping("/title/{title}")
    public BookResponse findBooksByTitle(@PathVariable String title){
        return bookService.findByTitle(title);
    }

    @GetMapping("/category/{category}")
    public List<BookResponse> findBooksByCategory(@PathVariable String category) {
        return bookService.findByCategory(category);
    }

    @GetMapping("/author/{authorName}")
    public BookResponse findBookByAuthorName(@PathVariable String authorName) {
        return bookService.findBookByAuthor(authorName);
    }

    @GetMapping("/with-authors")
    public List<BookWithAuthorResponse> getAllBooksWithAuthors() {
        return bookService.getAllBooksWithAuthors();
    }

}
