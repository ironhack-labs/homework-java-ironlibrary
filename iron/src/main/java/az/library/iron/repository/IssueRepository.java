package az.library.iron.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import az.library.iron.entity.Issue;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Integer>{
    List<Issue> findByIssueStudentUsn(String usn);

}
