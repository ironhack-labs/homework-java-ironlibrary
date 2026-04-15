package az.library.iron.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import az.library.iron.entity.Issue;
import az.library.iron.service.IssueService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/issues")
@RequiredArgsConstructor
public class IssueController {

    private final IssueService issueService;

    @PostMapping
    public Issue issueBook( @RequestParam String isbn,
                            @RequestParam String usn,
                            @RequestParam String issueDate,
                            @RequestParam String returnDate) {

        return issueService.issueBook(isbn, usn, issueDate, returnDate);
    }

    @GetMapping("/{usn}")
    public List<Issue> getBooksByStudent(@PathVariable String usn) {
        return issueService.getBooksByUsn(usn);
    }
}