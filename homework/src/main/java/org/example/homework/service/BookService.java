package org.example.homework.service;


import org.example.homework.DTO.request.AddBookRequest;
import org.example.homework.DTO.response.BookResponse;

import java.util.List;

public interface BookService {

    BookResponse addBook(AddBookRequest request);

    List<BookResponse> searchByTitle(String title);

    List<BookResponse> searchByCategory(String category);

    List<BookResponse> searchByAuthor(String authorName);

    List<BookResponse> getAllBooksWithAuthors();
}
