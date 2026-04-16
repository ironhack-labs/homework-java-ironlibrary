package org.example.lab.Controller;

import org.example.lab.dto.request.IssueBookRequest;
import org.example.lab.dto.response.IssueResponse;
import org.example.lab.dto.response.StudentIssuedBookResponse;
import org.example.lab.service.IssueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @PostMapping
    public IssueResponse issueBook(@RequestBody IssueBookRequest request) {
        return issueService.issueBook(request);
    }

    @GetMapping("/student/{usn}")
    public List<StudentIssuedBookResponse> getBooksByUsn(@PathVariable String usn) {
        return issueService.getBooksByUsn(usn);
    }
}
