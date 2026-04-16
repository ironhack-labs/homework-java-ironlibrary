package org.example.lab.dto.response;

public class IssueResponse {
    private String message;
    private String returnDate;

    public IssueResponse() {
    }

    public IssueResponse(String message, String returnDate) {
        this.message = message;
        this.returnDate = returnDate;
    }

    public String getMessage() {
        return message;
    }

    public String getReturnDate() {
        return returnDate;
    }
}
