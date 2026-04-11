package com.ironhack.ironlibrary.repository;

import com.ironhack.ironlibrary.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Integer> {
    List<Author> findByNameIgnoreCase(String name);
}