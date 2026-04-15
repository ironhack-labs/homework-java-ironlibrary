package az.library.iron.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import az.library.iron.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, String> {

}
