package org.example.homework.service;

import jakarta.transaction.Transactional;
import org.example.homework.model.Author;
import org.example.homework.model.Book;
import org.example.homework.model.Issue;
import org.example.homework.model.Student;
import org.example.homework.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class LibraryService {
    private final IssueRepository issueRepository;
    private final StudentRepository studentRepository;
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    public LibraryService(IssueRepository issueRepository,StudentRepository studentRepository,BookRepository bookRepository,AuthorRepository authorRepository){
        this.issueRepository=issueRepository;
        this.authorRepository=authorRepository;
        this.studentRepository=studentRepository;
        this.bookRepository=bookRepository;
    }

   @Transactional
    public void addBook(Book book, Author author){
        bookRepository.save(book);
        author.setAuthorBook(book);
        authorRepository.save(author);
   }

   @Transactional
    public String issueBook(String usn, String studentName, String isbn) {
       Student student = studentRepository.findById(usn).orElseGet(() -> studentRepository.save(new Student(usn, studentName)));

       Book book=bookRepository.findById(isbn).orElseThrow(()->new RuntimeException(("Book is not found with Isbn")+ isbn));

       LocalDateTime now=LocalDateTime.now();
       LocalDateTime returnDate=now.plusDays(7);

       DateTimeFormatter formatter=DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss z yyyy");
       String formattedReturnDate=returnDate.format(formatter);

       Issue issue=new Issue(now.toString(),formattedReturnDate, book, student);
       issueRepository.save(issue);
       return formattedReturnDate;
    }
    public List<Book> searchByTitle(String title){
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }
    public List<Book> searchByCategory(String category){
        return bookRepository.findByCategoryContainingIgnoreCase(category);
    }
    public List<Author> searchByAuthor(String name){
        return authorRepository.findByNameContainingIgnoreCase(name);
    }
    public List<Author> listAllBooksWithAuthors(){
        return authorRepository.findAll();
    }
    public List<Issue> listBooksByUsn(String usn){
        return issueRepository.findByIssueStudentUsn(usn);
    }
}
