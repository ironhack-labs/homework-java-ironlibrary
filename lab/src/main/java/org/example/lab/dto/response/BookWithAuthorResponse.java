package org.example.lab.dto.response;

public class BookWithAuthorResponse {
    private String isbn;
    private String title;
    private String category;
    private Integer quantity;
    private String authorName;
    private String authorEmail;


    public BookWithAuthorResponse() {
    }

    public BookWithAuthorResponse(String isbn, String title, String category, Integer quantity, String authorName, String authorEmail) {
        this.isbn = isbn;
        this.title = title;
        this.category = category;
        this.quantity = quantity;
        this.authorName = authorName;
        this.authorEmail = authorEmail;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getAuthorEmail() {
        return authorEmail;
    }
}
