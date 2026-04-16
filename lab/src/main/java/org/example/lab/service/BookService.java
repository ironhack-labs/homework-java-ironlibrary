package org.example.lab.service;

import org.example.lab.dto.request.AddBookRequest;
import org.example.lab.dto.response.BookResponse;
import org.example.lab.dto.response.BookWithAuthorResponse;
import org.example.lab.mapper.BookMapper;
import org.example.lab.model.Author;
import org.example.lab.model.Book;
import org.example.lab.repository.AuthorRepository;
import org.example.lab.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;


    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public BookResponse addBook(AddBookRequest request){
        Book book = BookMapper.toBook(request);
        Author author = new Author();
        author.setName(request.getAuthorName());
        author.setEmail(request.getAuthorEmail());
        author.setAuthorBook(book);

        bookRepository.save(book);
        authorRepository.save(author);

        return BookMapper.toBookResponse(book);

    }

    public BookResponse findByTitle(String title){
        Book book = bookRepository.findByTitle(title)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        return BookMapper.toBookResponse(book);
    }

    public List<BookResponse> findByCategory(String category){
        List<Book> books = bookRepository.findByCategory(category);
        List<BookResponse> responses = new ArrayList<>();
        for (Book book : books) {
            responses.add(BookMapper.toBookResponse(book));
        }

        return responses;
    }

    public BookResponse findBookByAuthor(String name){
        Author author= authorRepository.findByName(name);
        Book book = author.getAuthorBook();
        if (book == null) {
            throw new RuntimeException("Book not found for this author");
        }
        return BookMapper.toBookResponse(book);
    }

    public List<BookWithAuthorResponse> getAllBooksWithAuthors(){
        List<Author> authors = authorRepository.findAll();
        List<BookWithAuthorResponse> responses = new ArrayList<>();

        for (Author author : authors){
            if (author.getAuthorBook() != null){
                BookWithAuthorResponse dto = BookMapper.toBookWithAuthorResponse(author);
                responses.add(dto);
            }
        }
        return responses;

    }


}
