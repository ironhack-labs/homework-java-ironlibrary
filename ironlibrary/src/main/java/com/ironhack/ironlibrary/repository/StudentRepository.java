package com.ironhack.ironlibrary.repository;

import com.ironhack.ironlibrary.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, String> {
}