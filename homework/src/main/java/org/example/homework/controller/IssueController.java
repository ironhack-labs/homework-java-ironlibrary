package org.example.homework.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.homework.DTO.request.IssueBookRequest;
import org.example.homework.DTO.response.IssueResponse;
import org.example.homework.DTO.response.IssuedBookResponse;
import org.example.homework.service.IssueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
@RequiredArgsConstructor
public class IssueController {

    private final IssueService issueService;

    @PostMapping
    public ResponseEntity<IssueResponse> issueBook(@RequestBody @Valid IssueBookRequest request) {
        IssueResponse response = issueService.issueBook(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/student/{usn}")
    public ResponseEntity<List<IssuedBookResponse>> getBooksByUsn(@PathVariable String usn) {
        List<IssuedBookResponse> response = issueService.getBooksByUsn(usn);
        return ResponseEntity.ok(response);
    }
}
