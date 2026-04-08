package org.example.homework;

import org.example.homework.DTO.request.AddBookRequest;
import org.example.homework.DTO.response.BookResponse;
import org.example.homework.entity.Author;
import org.example.homework.entity.Book;
import org.example.homework.exceptions.ResourceAlreadyExistsException;
import org.example.homework.repository.AuthorRepository;
import org.example.homework.repository.BookRepository;
import org.example.homework.service.impl.BookServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceImplTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    private Book sampleBook;
    private Author sampleAuthor;
    private AddBookRequest sampleRequest;

    @BeforeEach
    void setUp() {
        sampleBook = new Book();
        sampleBook.setIsbn("978-3-16-148410-0");
        sampleBook.setTitle("The Notebook");
        sampleBook.setCategory("Romance");
        sampleBook.setQuantity(4);

        sampleAuthor = new Author();
        sampleAuthor.setAuthorId(1);
        sampleAuthor.setName("Nicholas Sparks");
        sampleAuthor.setEmail("nicholassparks@gmail.com");
        sampleAuthor.setAuthorBook(sampleBook);

        sampleRequest = new AddBookRequest(
                "978-3-16-148410-0",
                "The Notebook",
                "Romance",
                4,
                "Nicholas Sparks",
                "nicholassparks@gmail.com"
        );
    }

    @Test
    @DisplayName("Should successfully save book and author")
    void addBook_Success() {
        given(bookRepository.existsById(sampleRequest.isbn())).willReturn(false);
        given(bookRepository.save(any(Book.class))).willReturn(sampleBook);
        given(authorRepository.save(any(Author.class))).willReturn(sampleAuthor);

        BookResponse response = bookService.addBook(sampleRequest);

        assertAll("Book Response Validation",
                () -> assertNotNull(response),
                () -> assertEquals(sampleRequest.isbn(), response.isbn()),
                () -> assertEquals(sampleRequest.authorName(), response.authorName())
        );

        verify(bookRepository).existsById(sampleRequest.isbn());
        verify(bookRepository).save(any(Book.class));
        verify(authorRepository).save(any(Author.class));
    }

    @Test
    @DisplayName("Should throw ResourceAlreadyExistsException when ISBN exists")
    void addBook_AlreadyExists_ThrowsException() {
        given(bookRepository.existsById(sampleRequest.isbn())).willReturn(true);

        assertThrows(ResourceAlreadyExistsException.class, () -> bookService.addBook(sampleRequest));

        verify(bookRepository).existsById(sampleRequest.isbn());
        verify(bookRepository, never()).save(any());
        verify(authorRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should return books when searching by title")
    void searchByTitle_ReturnsList() {
        String title = "Notebook";
        given(bookRepository.findByTitleContainingIgnoreCase(title)).willReturn(List.of(sampleBook));
        given(authorRepository.findByAuthorBookIsbn(sampleBook.getIsbn())).willReturn(Optional.of(sampleAuthor));
        List<BookResponse> response = bookService.searchByTitle(title);

        assertFalse(response.isEmpty());
        assertEquals(sampleAuthor.getName(), response.get(0).authorName());

        verify(bookRepository).findByTitleContainingIgnoreCase(title);
    }

    @Test
    @DisplayName("Should return all books with their authors")
    void getAllBooksWithAuthors_ReturnsAll() {

        given(authorRepository.findAll()).willReturn(List.of(sampleAuthor));

        List<BookResponse> response = bookService.getAllBooksWithAuthors();

        assertEquals(1, response.size());
        assertEquals(sampleBook.getTitle(), response.get(0).title());
        verify(authorRepository).findAll();
    }

    @Test
    @DisplayName("Should handle case where author is missing for a book")
    void searchByTitle_AuthorNotFound_ReturnsNullAuthorFields() {

        given(bookRepository.findByTitleContainingIgnoreCase("Notebook")).willReturn(List.of(sampleBook));
        given(authorRepository.findByAuthorBookIsbn(sampleBook.getIsbn())).willReturn(Optional.empty());

        List<BookResponse> response = bookService.searchByTitle("Notebook");

        assertNull(response.get(0).authorName());
        assertNull(response.get(0).authorEmail());
    }
}