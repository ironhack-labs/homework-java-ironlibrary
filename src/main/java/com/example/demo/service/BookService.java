package com.example.demo.service;

import com.example.demo.entity.Author;
import com.example.demo.entity.Book;
import com.example.demo.entity.Issue;
import com.example.demo.entity.Student;
import com.example.demo.repository.BookRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    @Transactional(readOnly=true)
    public List<Book>findAllBooks(){
        return bookRepository.findAll();
    }
    @Transactional(readOnly = true)
    public Optional<Book> findById(String id){
        return bookRepository.findById(id);
    }
    @Transactional(readOnly = true)
    public List<Book> findByCategory(String category){
        return bookRepository.findByCategory(category);
    }
    @Transactional(readOnly = true)
    public List<Book> findByAuthorId(Integer id){
        return bookRepository.findByAuthorId(id);
    }
    @Transactional
    public Book createBook(String isbn, String title, String category, Integer quantity, Author author, Issue issue, Student student){
        Book book =new Book(isbn,title,category,quantity,author,issue,student);
        return bookRepository.save(book);
    }
    @Transactional(readOnly = true)
    public List<String>listBookWithAuthorNames(){
        return bookRepository.findAll()
                .stream()
                .map(book -> {
                    if (book.getAuthor() == null) {
                        throw new RuntimeException("Book '" + book.getTitle() + "' has no author assigned.");
                    }
                    if (book.getAuthor().getName() == null) {
                        throw new RuntimeException("Book '" + book.getTitle() + "' author name is null.");
                    }
                    return book.getTitle() + " : " + book.getAuthor().getName();
                })
                .toList();
    }
    @Transactional(readOnly = true)
    public List<String>listBookWithStudentUsn(){
        return bookRepository.findAll().stream().map(book -> book.getTitle()+" : "+book.getStudent().getUsn()).toList();
    }
}
