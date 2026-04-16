package org.example.lab.repository;

import org.example.lab.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, String> {
    Optional<Book> findByTitle(String title);

    List<Book> findByCategory(String category);
}
