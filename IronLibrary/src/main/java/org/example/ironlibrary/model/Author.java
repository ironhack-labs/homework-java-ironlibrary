package org.example.ironlibrary.model;

public class Author {
    private static int counter = 1;

    private int authorId;

    private String name;

    private String email;

    private Book authorBook;

    public Author(String name, String email, Book authorBook) {
        this.authorId = counter++;
        this.name = name;
        this.email = email;
        this.authorBook = authorBook;
    }
    public int getAuthorId() {
        return authorId; }
    public String getName() {
        return name; }
    public String getEmail() {
        return email; }
    public Book getAuthorBook() {
        return authorBook; }

    public void setName(String name) {
        this.name = name; }
    public void setEmail(String email) {
        this.email = email; }
    public void setAuthorBook(Book authorBook) {
        this.authorBook = authorBook; }
}
