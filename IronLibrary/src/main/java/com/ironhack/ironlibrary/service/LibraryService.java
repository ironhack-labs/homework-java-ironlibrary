package com.ironhack.ironlibrary.service;

import com.ironhack.ironlibrary.entity.*;
import com.ironhack.ironlibrary.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class LibraryService {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private IssueRepository issueRepository;

    public void addBook(String isbn, String title, String category,
                        String authorName, String authorMail, int quantity) {
        if (bookRepository.existsById(isbn)) {
            throw new IllegalArgumentException("Book with ISBN " + isbn + " already exists.");
        }
        Book book = new Book(isbn, title, category, quantity);
        bookRepository.save(book);

        Author author = new Author(authorName, authorMail, book);
        authorRepository.save(author);
    }

    public List<Book> searchByTitle(String title) {
        List<Book> books = bookRepository.findByTitleContainingIgnoreCase(title);
        if (books.isEmpty()) {
            throw new IllegalArgumentException("No books found with title: " + title);
        }
        return books;
    }

    public List<Book> searchByCategory(String category) {
        List<Book> books = bookRepository.findByCategoryContainingIgnoreCase(category);
        if (books.isEmpty()) {
            throw new IllegalArgumentException("No books found in category: " + category);
        }
        return books;
    }

    public List<Book> searchByAuthor(String name) {
        List<Author> authors = authorRepository.findByNameContainingIgnoreCase(name);
        if (authors.isEmpty()) {
            throw new IllegalArgumentException("No authors found with name: " + name);
        }
        List<Book> books = new ArrayList<>();
        for (Author author : authors) {
            books.add(author.getAuthorBook());
        }
        return books;
    }

    public List<Author> listAllBooksWithAuthors() {
        return authorRepository.findAll();
    }

    public String issueBook(String usn, String name, String isbn) {
        Book book = bookRepository.findById(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ISBN: " + isbn));

        if (book.getQuantity() <= 0) {
            throw new IllegalArgumentException("No copies available for: " + book.getTitle());
        }

        Student student = studentRepository.findById(usn)
                .orElseGet(() -> studentRepository.save(new Student(usn, name)));

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime returnDate = now.plusDays(7);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        Issue issue = new Issue(
                now.format(formatter),
                returnDate.format(formatter),
                student,
                book
        );
        issueRepository.save(issue);

        book.setQuantity(book.getQuantity() - 1);
        bookRepository.save(book);

        return returnDate.format(formatter);
    }

    public List<Issue> listBooksByUsn(String usn) {
        Student student = studentRepository.findById(usn)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with USN: " + usn));
        List<Issue> issues = issueRepository.findByIssueStudent(student);
        if (issues.isEmpty()) {
            throw new IllegalArgumentException("No issued books found for USN: " + usn);
        }
        return issues;
    }
}