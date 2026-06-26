package com.ironhack.mapper;

import com.ironhack.dto.response.BookResponse;
import com.ironhack.dto.response.IssueResponse;
import com.ironhack.entity.AuthorEntity;
import com.ironhack.entity.BookEntity;
import com.ironhack.entity.IssueEntity;
import com.ironhack.entity.StudentEntity;
import com.ironhack.model.Author;
import com.ironhack.model.Book;
import com.ironhack.model.Issue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class LibraryMapperTest {

    private LibraryMapper libraryMapper;
    private BookEntity bookEntity;
    private AuthorEntity authorEntity;
    private StudentEntity studentEntity;

    @BeforeEach
    void setUp() {
        libraryMapper = new LibraryMapper();
        bookEntity = new BookEntity("978-3-16-148410-0", "The Notebook", "Romance", 4);
        authorEntity = new AuthorEntity("Nicholas Sparks", "nicholassparks@gmail.com", bookEntity);
        authorEntity.setAuthorId(1);
        studentEntity = new StudentEntity("09003688800", "John Doe");
    }

    @Test
    void toModel_shouldMapBookEntityToBook() {
        Book book = libraryMapper.toModel(bookEntity);

        assertEquals("978-3-16-148410-0", book.getIsbn());
        assertEquals("The Notebook", book.getTitle());
        assertEquals("Romance", book.getCategory());
        assertEquals(4, book.getQuantity());
    }

    @Test
    void toEntity_shouldMapBookToBookEntity() {
        Book book = new Book("978-3-17-148410-0", "Da Vinci Code", "Mystery", 5);

        BookEntity entity = libraryMapper.toEntity(book);

        assertEquals("978-3-17-148410-0", entity.getIsbn());
        assertEquals("Da Vinci Code", entity.getTitle());
    }

    @Test
    void toModel_shouldMapAuthorEntityToAuthor() {
        Author author = libraryMapper.toModel(authorEntity);

        assertEquals(1, author.getAuthorId());
        assertEquals("Nicholas Sparks", author.getName());
        assertEquals("The Notebook", author.getAuthorBook().getTitle());
    }

    @Test
    void toBookResponse_shouldMapBookWithoutAuthor() {
        BookResponse response = libraryMapper.toBookResponse(bookEntity);

        assertEquals("978-3-16-148410-0", response.getIsbn());
        assertNull(response.getAuthorName());
    }

    @Test
    void toBookResponse_shouldMapBookWithAuthor() {
        BookResponse response = libraryMapper.toBookResponse(bookEntity, authorEntity);

        assertEquals("Nicholas Sparks", response.getAuthorName());
        assertEquals("nicholassparks@gmail.com", response.getAuthorEmail());
    }

    @Test
    void toIssueResponse_shouldMapIssueEntity() {
        IssueEntity issueEntity = new IssueEntity(
                "Mon Aug 01 19:45:40 EEST 2022",
                "2022-08-01 16:45:40.636000",
                studentEntity,
                bookEntity
        );

        IssueResponse response = libraryMapper.toIssueResponse(issueEntity);

        assertEquals("The Notebook", response.getBookTitle());
        assertEquals("John Doe", response.getStudentName());
        assertEquals("2022-08-01 16:45:40.636000", response.getReturnDate());
    }

    @Test
    void toModel_shouldMapIssueEntityToIssue() {
        IssueEntity issueEntity = new IssueEntity(
                "Mon Aug 01 19:45:40 EEST 2022",
                "2022-08-01 16:45:40.636000",
                studentEntity,
                bookEntity
        );
        issueEntity.setIssueId(10);

        Issue issue = libraryMapper.toModel(issueEntity);

        assertNotNull(issue);
        assertEquals(10, issue.getIssueId());
        assertEquals("John Doe", issue.getIssueStudent().getName());
        assertEquals("The Notebook", issue.getIssueBook().getTitle());
    }
}
