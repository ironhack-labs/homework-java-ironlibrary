package com.ironhack.controller;

import com.ironhack.dto.response.BookResponse;
import com.ironhack.dto.response.IssueResponse;
import com.ironhack.model.MenuOption;
import com.ironhack.service.LibraryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LibraryMenuControllerTest {

    @Mock
    private LibraryService libraryService;

    private LibraryMenuController controller;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        controller = new LibraryMenuController(libraryService);
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @Test
    void displayMenu_shouldShowAllOptions() {
        controller.displayMenu();

        String output = outputStream.toString();
        assertTrue(output.contains("1. Add a book"));
        assertTrue(output.contains("7. List books by usn"));
        assertTrue(output.contains("8. List books to be returned today"));
        assertTrue(output.contains("9. Exit"));
    }

    @Test
    void handleMenuOption_shouldReturnFalseForExit() {
        assertFalse(controller.handleMenuOption(MenuOption.EXIT));
    }

    @Test
    void printBookTable_shouldFormatBooksWithoutAuthor() {
        List<BookResponse> books = List.of(
                new BookResponse("978-3-16-148410-0", "The Notebook", "Romance", 4)
        );

        controller.printBookTable(books, false);

        String output = outputStream.toString();
        assertTrue(output.contains("Book ISBN"));
        assertTrue(output.contains("The Notebook"));
        assertTrue(output.contains("Romance"));
    }

    @Test
    void printBookTable_shouldFormatBooksWithAuthor() {
        List<BookResponse> books = List.of(
                new BookResponse(
                        "978-3-16-148410-0",
                        "The Notebook",
                        "Romance",
                        4,
                        "Nicholas Sparks",
                        "nicholassparks@gmail.com"
                )
        );

        controller.printBookTable(books, true);

        String output = outputStream.toString();
        assertTrue(output.contains("Author name"));
        assertTrue(output.contains("Nicholas Sparks"));
        assertTrue(output.contains("nicholassparks@gmail.com"));
    }

    @Test
    void printIssueTable_shouldFormatIssuedBooks() {
        List<IssueResponse> issues = List.of(
                new IssueResponse("Da Vinci Code", "John Doe", "2022-08-01 16:45:40.636000")
        );

        controller.printIssueTable(issues);

        String output = outputStream.toString();
        assertTrue(output.contains("Book Title"));
        assertTrue(output.contains("Da Vinci Code"));
        assertTrue(output.contains("John Doe"));
    }
}
