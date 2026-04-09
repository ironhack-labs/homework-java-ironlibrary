package org.example.ironlibrary;

import org.example.ironlibrary.model.Book;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BookTest {

    @Test
    void testBookCreation() {
        Book book = new Book("123", "Test", "Fiction", 5);

        assertEquals("Test", book.getTitle());
        assertEquals(5, book.getQuantity());
    }
}
