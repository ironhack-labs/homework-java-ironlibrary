package az.library.iron.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import az.library.iron.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, String> {

    List<Book> findByTitle(String title);

    List<Book> findByCategory(String category);

    Book findByAuthorId(Long authorId);

        List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByCategoryIgnoreCase(String category);


}
