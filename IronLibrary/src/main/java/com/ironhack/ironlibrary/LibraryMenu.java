package com.ironhack.ironlibrary;

import com.ironhack.ironlibrary.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class LibraryMenu implements CommandLineRunner {

    @Autowired
    private LibraryService libraryService;

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void run(String... args) {
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1" -> addBook();
                case "2" -> searchByTitle();
                case "3" -> searchByCategory();
                case "4" -> searchByAuthor();
                case "5" -> listAllBooks();
                case "6" -> issueBook();
                case "7" -> listBooksByUsn();
                case "8" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please enter 1-8.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== Iron Library ===");
        System.out.println("1. Add a book");
        System.out.println("2. Search book by title");
        System.out.println("3. Search book by category");
        System.out.println("4. Search book by author");
        System.out.println("5. List all books along with author");
        System.out.println("6. Issue book to student");
        System.out.println("7. List books by usn");
        System.out.println("8. Exit");
    }

    private void addBook() {
        try {
            System.out.print("Enter isbn : ");
            String isbn = scanner.nextLine().trim();
            System.out.print("Enter title : ");
            String title = scanner.nextLine().trim();
            System.out.print("Enter category : ");
            String category = scanner.nextLine().trim();
            System.out.print("Enter Author name : ");
            String authorName = scanner.nextLine().trim();
            System.out.print("Enter Author mail : ");
            String authorMail = scanner.nextLine().trim();
            System.out.print("Enter number of books : ");
            int quantity = Integer.parseInt(scanner.nextLine().trim());

            libraryService.addBook(isbn, title, category, authorName, authorMail, quantity);
            System.out.println("Book added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity. Please enter a number.");
        } catch (Exception e) {
            System.out.println("Error adding book: " + e.getMessage());
        }
    }

    private void searchByTitle() {
        try {
            System.out.print("Enter title : ");
            String title = scanner.nextLine().trim();
            var books = libraryService.searchByTitle(title);
            printBookHeader();
            books.forEach(b -> printBookRow(b.getIsbn(), b.getTitle(), b.getCategory(), b.getQuantity()));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void searchByCategory() {
        try {
            System.out.print("Enter category : ");
            String category = scanner.nextLine().trim();
            var books = libraryService.searchByCategory(category);
            printBookHeader();
            books.forEach(b -> printBookRow(b.getIsbn(), b.getTitle(), b.getCategory(), b.getQuantity()));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void searchByAuthor() {
        try {
            System.out.print("Enter name : ");
            String name = scanner.nextLine().trim();
            var books = libraryService.searchByAuthor(name);
            printBookHeader();
            books.forEach(b -> printBookRow(b.getIsbn(), b.getTitle(), b.getCategory(), b.getQuantity()));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void listAllBooks() {
        try {
            var entries = libraryService.listAllBooksWithAuthors();
            System.out.printf("%-25s %-20s %-12s %-16s %-20s %-30s%n",
                    "Book ISBN", "Book Title", "Category", "No of Books", "Author name", "Author mail");
            entries.forEach(e -> System.out.printf("%-25s %-20s %-12s %-16d %-20s %-30s%n",
                    e.getAuthorBook().getIsbn(),
                    e.getAuthorBook().getTitle(),
                    e.getAuthorBook().getCategory(),
                    e.getAuthorBook().getQuantity(),
                    e.getName(),
                    e.getEmail()));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void issueBook() {
        try {
            System.out.print("Enter usn : ");
            String usn = scanner.nextLine().trim();
            System.out.print("Enter name : ");
            String name = scanner.nextLine().trim();
            System.out.print("Enter book ISBN : ");
            String isbn = scanner.nextLine().trim();

            String returnDate = libraryService.issueBook(usn, name, isbn);
            System.out.println("Book issued. Return date : " + returnDate);
        } catch (Exception e) {
            System.out.println("Error issuing book: " + e.getMessage());
        }
    }

    private void listBooksByUsn() {
        try {
            System.out.print("Enter usn : ");
            String usn = scanner.nextLine().trim();
            var issues = libraryService.listBooksByUsn(usn);
            System.out.printf("%-20s %-16s %-30s%n", "Book Title", "Student Name", "Return date");
            issues.forEach(i -> System.out.printf("%-20s %-16s %-30s%n",
                    i.getIssueBook().getTitle(),
                    i.getIssueStudent().getName(),
                    i.getReturnDate()));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void printBookHeader() {
        System.out.printf("%-25s %-20s %-12s %-12s%n",
                "Book ISBN", "Book Title", "Category", "No of Books");
    }

    private void printBookRow(String isbn, String title, String category, int quantity) {
        System.out.printf("%-25s %-20s %-12s %-12d%n", isbn, title, category, quantity);
    }
}