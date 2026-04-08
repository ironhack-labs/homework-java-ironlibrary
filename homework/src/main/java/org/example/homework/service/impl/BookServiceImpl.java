package org.example.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.homework.DTO.request.AddBookRequest;
import org.example.homework.DTO.response.BookResponse;
import org.example.homework.entity.Author;
import org.example.homework.entity.Book;
import org.example.homework.exceptions.ResourceAlreadyExistsException;
import org.example.homework.repository.AuthorRepository;
import org.example.homework.repository.BookRepository;
import org.example.homework.service.BookService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Override
    public BookResponse addBook(AddBookRequest request) {
        if (bookRepository.existsById(request.isbn())) {
            throw new ResourceAlreadyExistsException(
                    "Book already exists with isbn: " + request.isbn()
            );
        }

        Book book = new Book();
        book.setIsbn(request.isbn());
        book.setTitle(request.title());
        book.setCategory(request.category());
        book.setQuantity(request.quantity());

        Book savedBook = bookRepository.save(book);

        Author author = new Author();
        author.setName(request.authorName());
        author.setEmail(request.authorEmail());
        author.setAuthorBook(savedBook);

        Author savedAuthor = authorRepository.save(author);

        return mapToBookResponse(savedBook, savedAuthor);
    }


    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::mapBookToResponseUsingAuthorLookup)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> searchByCategory(String category) {
        return bookRepository.findByCategoryContainingIgnoreCase(category)
                .stream()
                .map(this::mapBookToResponseUsingAuthorLookup)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> searchByAuthor(String authorName) {
        return authorRepository.findByNameContainingIgnoreCase(authorName)
                .stream()
                .map(author -> mapToBookResponse(author.getAuthorBook(), author))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> getAllBooksWithAuthors() {
        return authorRepository.findAll()
                .stream()
                .map(author -> mapToBookResponse(author.getAuthorBook(), author))
                .toList();
    }

    private BookResponse mapBookToResponseUsingAuthorLookup(Book book) {
        Author author = authorRepository.findByAuthorBookIsbn(book.getIsbn()).orElse(null);
        return mapToBookResponse(book, author);
    }

    private BookResponse mapToBookResponse(Book book, Author author) {
        return new BookResponse(
                book.getIsbn(),
                book.getTitle(),
                book.getCategory(),
                book.getQuantity(),
                author != null ? author.getName() : null,
                author != null ? author.getEmail() : null
        );
    }
}
