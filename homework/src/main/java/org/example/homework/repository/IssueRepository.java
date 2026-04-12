package org.example.homework.repository;

import org.example.homework.model.Issue;
import org.example.homework.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IssueRepository extends JpaRepository<Issue,Integer>{
    List<Issue> findByIssueStudentUsn(String usn);
    List<Issue> findByIssueBookIsbn(String isbn);
}