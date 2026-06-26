package com.ironhack.dto.request;

public class AddBookRequest {

    private String isbn;
    private String title;
    private String category;
    private String authorName;
    private String authorEmail;
    private Integer quantity;

    public AddBookRequest() {
    }

    public AddBookRequest(String isbn, String title, String category, String authorName,
                          String authorEmail, Integer quantity) {
        this.isbn = isbn;
        this.title = title;
        this.category = category;
        this.authorName = authorName;
        this.authorEmail = authorEmail;
        this.quantity = quantity;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getAuthorEmail() {
        return authorEmail;
    }

    public void setAuthorEmail(String authorEmail) {
        this.authorEmail = authorEmail;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
