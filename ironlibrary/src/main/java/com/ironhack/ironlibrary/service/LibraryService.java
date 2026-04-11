package com.ironhack.ironlibrary.service;

import com.ironhack.ironlibrary.entity.Author;
import com.ironhack.ironlibrary.entity.Book;
import com.ironhack.ironlibrary.entity.Issue;

import java.util.List;

public interface LibraryService {

    void addBook(String isbn, String title, String category, String authorName, String authorEmail, int quantity);

    List<Book> searchBookByTitle(String title);

    List<Book> searchBookByCategory(String category);

    List<Author> searchBookByAuthor(String authorName);

    List<Author> listAllBooksWithAuthors();

    Issue issueBookToStudent(String usn, String studentName, String isbn);

    List<Issue> listBooksByUsn(String usn);
}