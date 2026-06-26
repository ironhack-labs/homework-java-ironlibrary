package com.ironhack.repository;

import com.ironhack.entity.IssueEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IssueRepository extends JpaRepository<IssueEntity, Integer> {

    List<IssueEntity> findByIssueStudentUsn(String usn);

    @Query("SELECT i FROM IssueEntity i WHERE i.returnDate LIKE :datePrefix%")
    List<IssueEntity> findByReturnDateStartingWith(@Param("datePrefix") String datePrefix);
}
