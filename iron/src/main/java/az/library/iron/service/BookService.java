package az.library.iron.service;

import az.library.iron.repository.AuthorRepository;
import java.util.List;

import org.springframework.stereotype.Service;

import az.library.iron.dto.bookDto.addNewBookDTO;
import az.library.iron.entity.Author;
import az.library.iron.entity.Book;
import az.library.iron.repository.BookRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> searchByCategory(String category) {
        return bookRepository.findByCategoryIgnoreCase(category);
    }

    public List<Author> searchByAuthor(String name) {
        return authorRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
}
