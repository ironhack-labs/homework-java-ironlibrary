package org.example.lab.mapper;

import org.example.lab.dto.request.AddBookRequest;
import org.example.lab.dto.response.BookResponse;
import org.example.lab.dto.response.BookWithAuthorResponse;
import org.example.lab.model.Author;
import org.example.lab.model.Book;

public class BookMapper {

    public static Book toBook(AddBookRequest request){
        return new Book(
                request.getIsbn(),
                request.getTitle(),
                request.getCategory(),
                request.getQuantity()
        );
            }
    public static BookResponse toBookResponse(Book book){
            return new BookResponse(
                    book.getIsbn(),
                    book.getTitle(),
                    book.getCategory(),
                    book.getQuantity()
            );
    }

    public static BookWithAuthorResponse toBookWithAuthorResponse(Author author) {
        Book book = author.getAuthorBook();
        return new BookWithAuthorResponse(
                book.getIsbn(),
                book.getTitle(),
                book.getCategory(),
                book.getQuantity(),
                author.getName(),
                author.getEmail()
        );
    }
}
