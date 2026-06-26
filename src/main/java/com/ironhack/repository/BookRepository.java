package com.ironhack.repository;

import com.ironhack.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<BookEntity, String> {

    List<BookEntity> findByTitleIgnoreCase(String title);

    List<BookEntity> findByCategoryIgnoreCase(String category);
}
