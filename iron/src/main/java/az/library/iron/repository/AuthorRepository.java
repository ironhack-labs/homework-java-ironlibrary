package az.library.iron.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import az.library.iron.entity.Author;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Integer>{

        List<Author> findByNameContainingIgnoreCase(String name);

}
