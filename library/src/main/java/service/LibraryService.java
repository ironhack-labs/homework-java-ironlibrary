package service;
import entity.*;
import org.springframework.stereotype.Service;
import repository.*;

import java.time.LocalDate;
import java.util.List;

@Service
public class LibraryService {

    private final BookRepository bookRepo;
    private final AuthorRepository authorRepo;
    private final StudentRepository studentRepo;
    private final IssueRepository issueRepo;

    public LibraryService(BookRepository bookRepo,
                          AuthorRepository authorRepo,
                          StudentRepository studentRepo,
                          IssueRepository issueRepo) {
        this.bookRepo = bookRepo;
        this.authorRepo = authorRepo;
        this.studentRepo = studentRepo;
        this.issueRepo = issueRepo;
    }

    public void addBook(Book book, String authorName, String email) {

        if (bookRepo.existsById(book.getIsbn())) {
            throw new RuntimeException("Book already exists");
        }

        bookRepo.save(book);

        Author author = new Author(authorName, email, book);
        authorRepo.save(author);
    }

    public List<Book> searchByTitle(String title) {
        return bookRepo.findByTitle(title);
    }

    public List<Book> searchByCategory(String category) {
        return bookRepo.findByCategory(category);
    }

    public List<Author> searchByAuthor(String name) {
        return authorRepo.findByName(name);
    }

    public LocalDate issueBook(String usn, String name, String isbn) {

        Book book = bookRepo.findById(isbn)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getQuantity() <= 0) {
            throw new RuntimeException("Out of stock");
        }

        Student student = studentRepo.findById(usn)
                .orElseGet(() -> studentRepo.save(new Student(usn, name)));

        Issue issue = new Issue(
                LocalDate.now(),
                LocalDate.now().plusDays(7),
                student,
                book
        );

        issueRepo.save(issue);

        book.setQuantity(book.getQuantity() - 1);
        bookRepo.save(book);

        return issue.getReturnDate();
    }

    public List<Issue> getBooksByUsn(String usn) {
        return issueRepo.findByIssueStudent_Usn(usn);
    }
}
