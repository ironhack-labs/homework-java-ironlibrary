package com.ironhack.dto.response;

public class IssueResponse {

    private String bookTitle;
    private String studentName;
    private String returnDate;
    private String issueReturnMessage;

    public IssueResponse() {
    }

    public IssueResponse(String bookTitle, String studentName, String returnDate) {
        this.bookTitle = bookTitle;
        this.studentName = studentName;
        this.returnDate = returnDate;
    }

    public IssueResponse(String issueReturnMessage) {
        this.issueReturnMessage = issueReturnMessage;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public String getIssueReturnMessage() {
        return issueReturnMessage;
    }

    public void setIssueReturnMessage(String issueReturnMessage) {
        this.issueReturnMessage = issueReturnMessage;
    }
}
