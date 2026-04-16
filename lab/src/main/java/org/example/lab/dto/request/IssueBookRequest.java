package org.example.lab.dto.request;

public class IssueBookRequest {
    private String usn;
    private String studentName;
    private String isbn;

    public IssueBookRequest() {
    }

    public IssueBookRequest(String usn, String studentName, String isbn) {
        this.usn = usn;
        this.studentName = studentName;
        this.isbn = isbn;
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

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
