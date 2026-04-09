package org.example.ironlibrary;

import org.example.ironlibrary.model.Book;
import org.example.ironlibrary.model.Issue;
import org.example.ironlibrary.model.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IssueTest {
    @Test
    void testIssueBook() {
        Book book = new Book("1", "Java", "Tech", 2);
        Student student = new Student("001", "Ali");

        Issue issue = new Issue("today", "after 7 days", student, book);

        assertEquals("Java", issue.getIssueBook().getTitle());
    }
}
