package org.example.homework.service;

import org.example.homework.DTO.request.IssueBookRequest;
import org.example.homework.DTO.response.IssueResponse;
import org.example.homework.DTO.response.IssuedBookResponse;

import java.util.List;

public interface IssueService {

    IssueResponse issueBook(IssueBookRequest request);

    List<IssuedBookResponse> getBooksByUsn(String usn);
}
