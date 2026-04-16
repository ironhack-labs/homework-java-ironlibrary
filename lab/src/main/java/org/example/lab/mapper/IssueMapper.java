package org.example.lab.mapper;

import org.example.lab.dto.response.IssueResponse;
import org.example.lab.dto.response.StudentIssuedBookResponse;
import org.example.lab.model.Issue;

public class IssueMapper {

    public static IssueResponse toIssueResponse(Issue issue) {
        return new IssueResponse(
                "Book issued successfully",
                issue.getReturnDate()
        );
    }

    public static StudentIssuedBookResponse toStudentIssuedBookResponse(Issue issue) {
        return new StudentIssuedBookResponse(
                issue.getIssueBook().getTitle(),
                issue.getIssueStudent().getName(),
                issue.getReturnDate()
        );
    }
}
