package com.ironhack.ironlibrary.repository;

import com.ironhack.ironlibrary.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, Integer> {
    List<Issue> findByIssueStudentUsn(String usn);
}