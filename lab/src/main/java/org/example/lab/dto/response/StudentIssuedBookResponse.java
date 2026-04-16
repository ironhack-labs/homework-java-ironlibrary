package org.example.lab.dto.response;

public class StudentIssuedBookResponse {

    private String bookTitle;
    private String studentName;
    private String returnDate;

    public StudentIssuedBookResponse() {
    }

    public StudentIssuedBookResponse(String bookTitle, String studentName, String returnDate) {
        this.bookTitle = bookTitle;
        this.studentName = studentName;
        this.returnDate = returnDate;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getReturnDate() {
        return returnDate;
    }
}
