package org.example.lab.dto.response;

public class BookResponse
{
    private String isbn;
    private String title;
    private String category;
    private Integer quantity;

    public BookResponse() {
    }

    public BookResponse(String isbn, String title, String category, Integer quantity) {
        this.isbn = isbn;
        this.title = title;
        this.category = category;
        this.quantity = quantity;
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
}
