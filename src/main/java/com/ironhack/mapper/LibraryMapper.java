package com.ironhack.mapper;

import com.ironhack.dto.response.BookResponse;
import com.ironhack.dto.response.IssueResponse;
import com.ironhack.entity.AuthorEntity;
import com.ironhack.entity.BookEntity;
import com.ironhack.entity.IssueEntity;
import com.ironhack.model.Author;
import com.ironhack.model.Book;
import com.ironhack.model.Issue;
import com.ironhack.model.Student;
import org.springframework.stereotype.Component;

@Component
public class LibraryMapper {

    public Book toModel(BookEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Book(entity.getIsbn(), entity.getTitle(), entity.getCategory(), entity.getQuantity());
    }

    public BookEntity toEntity(Book model) {
        if (model == null) {
            return null;
        }
        return new BookEntity(model.getIsbn(), model.getTitle(), model.getCategory(), model.getQuantity());
    }

    public Author toModel(AuthorEntity entity) {
        if (entity == null) {
            return null;
        }
        Author author = new Author(entity.getName(), entity.getEmail(), toModel(entity.getAuthorBook()));
        author.setAuthorId(entity.getAuthorId());
        return author;
    }

    public Issue toModel(IssueEntity entity) {
        if (entity == null) {
            return null;
        }
        Student student = new Student(entity.getIssueStudent().getUsn(), entity.getIssueStudent().getName());
        Book book = toModel(entity.getIssueBook());
        Issue issue = new Issue(entity.getIssueDate(), entity.getReturnDate(), student, book);
        issue.setIssueId(entity.getIssueId());
        return issue;
    }

    public BookResponse toBookResponse(BookEntity book) {
        return new BookResponse(book.getIsbn(), book.getTitle(), book.getCategory(), book.getQuantity());
    }

    public BookResponse toBookResponse(BookEntity book, AuthorEntity author) {
        if (author == null) {
            return toBookResponse(book);
        }
        return new BookResponse(
                book.getIsbn(),
                book.getTitle(),
                book.getCategory(),
                book.getQuantity(),
                author.getName(),
                author.getEmail()
        );
    }

    public IssueResponse toIssueResponse(IssueEntity issue) {
        return new IssueResponse(
                issue.getIssueBook().getTitle(),
                issue.getIssueStudent().getName(),
                issue.getReturnDate()
        );
    }
}
