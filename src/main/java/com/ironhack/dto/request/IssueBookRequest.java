package com.ironhack.dto.request;

public class IssueBookRequest {

    private String usn;
    private String studentName;
    private String bookIsbn;

    public IssueBookRequest() {
    }

    public IssueBookRequest(String usn, String studentName, String bookIsbn) {
        this.usn = usn;
        this.studentName = studentName;
        this.bookIsbn = bookIsbn;
    }

    public String getUsn() {
        return usn;
    }

    public void setUsn(String usn) {
        this.usn = usn;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getBookIsbn() {
        return bookIsbn;
    }

    public void setBookIsbn(String bookIsbn) {
        this.bookIsbn = bookIsbn;
    }
}
