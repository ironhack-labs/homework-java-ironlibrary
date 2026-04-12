package org.example.homework;

import org.example.homework.model.*;
import org.example.homework.repository.IssueRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class LibraryRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private IssueRepository issueRepository;

    @Test
    void testIssueProcessAndSearch() {

        Student student = new Student("09003688800", "John Doe");
        Book book = new Book("978-3-17-148410-0", "Da Vinci Code", "Mystery", 5);

        entityManager.persist(student);
        entityManager.persist(book);

        Issue issue = new Issue("2026-04-13", "2026-04-20", book, student);
        entityManager.persist(issue);
        entityManager.flush();


        List<Issue> results = issueRepository.findByIssueStudentUsn("09003688800");


        assertFalse(results.isEmpty(), "Issue must found!");
        assertEquals("John Doe", results.get(0).getIssueStudent().getName());
        assertEquals("Da Vinci Code", results.get(0).getIssueBook().getTitle());
    }
}
