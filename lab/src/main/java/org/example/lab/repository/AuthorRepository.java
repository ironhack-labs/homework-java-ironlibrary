package org.example.lab.repository;

import org.example.lab.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author,Integer> {
    Author findByName(String name);

}
