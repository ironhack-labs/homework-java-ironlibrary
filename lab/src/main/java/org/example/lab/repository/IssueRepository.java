package org.example.lab.repository;

import org.example.lab.model.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IssueRepository extends JpaRepository<Issue,Integer> {
    List<Issue> findByIssueStudentUsn(String usn);
}
