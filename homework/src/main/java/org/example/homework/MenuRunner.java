package org.example.homework;

import org.example.homework.model.*;
import org.example.homework.service.LibraryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class MenuRunner implements CommandLineRunner {

    private final LibraryService libraryService;

    public MenuRunner(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add a book");
            System.out.println("2. Search book by title");
            System.out.println("3. Search book by category");
            System.out.println("4. Search book by Author");
            System.out.println("5. List all books along with author");
            System.out.println("6. Issue book to student");
            System.out.println("7. List books by usn");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter isbn : ");
                        String isbn = scanner.nextLine();
                        System.out.print("Enter title : ");
                        String title = scanner.nextLine();
                        System.out.print("Enter category : ");
                        String category = scanner.nextLine();
                        System.out.print("Enter Author name : ");
                        String authorName = scanner.nextLine();
                        System.out.print("Enter Author mail : ");
                        String authorMail = scanner.nextLine();
                        System.out.print("Enter number of books : ");
                        int quantity = Integer.parseInt(scanner.nextLine());

                        Book book = new Book(isbn, title, category, quantity);
                        Author author = new Author(authorName, authorMail, book);
                        libraryService.addBook(book, author);
                        System.out.println("Book and Author added successfully!");
                        break;

                    case "2":
                        System.out.print("Enter title : ");
                        String sTitle = scanner.nextLine();
                        printBookHeader();
                        libraryService.searchByTitle(sTitle).forEach(this::printBook);
                        break;

                    case "3":
                        System.out.print("Enter category : ");
                        String sCat = scanner.nextLine();
                        printBookHeader();
                        libraryService.searchByCategory(sCat).forEach(this::printBook);
                        break;

                    case "4":
                        System.out.print("Enter Author name : ");
                        String sAuth = scanner.nextLine();
                        printBookHeader();
                        libraryService.searchByAuthor(sAuth).forEach(a -> printBook(a.getAuthorBook()));
                        break;

                    case "5":
                        System.out.println(String.format("%-20s %-20s %-15s %-10s %-20s %-20s",
                                "Book ISBN", "Book Title", "Category", "Quantity", "Author Name", "Author Mail"));
                        libraryService.listAllBooksWithAuthors().forEach(a -> {
                            Book b = a.getAuthorBook();
                            System.out.println(String.format("%-20s %-20s %-15s %-10d %-20s %-20s",
                                    b.getIsbn(), b.getTitle(), b.getCategory(), b.getQuantity(), a.getName(), a.getEmail()));
                        });
                        break;

                    case "6":
                        System.out.print("Enter usn : ");
                        String usn = scanner.nextLine();
                        System.out.print("Enter name : ");
                        String sName = scanner.nextLine();
                        System.out.print("Enter book ISBN : ");
                        String bIsbn = scanner.nextLine();
                        String rDate = libraryService.issueBook(usn, sName, bIsbn);
                        System.out.println("Book issued. Return date : " + rDate);
                        break;

                    case "7":
                        System.out.print("Enter usn : ");
                        String sUsn = scanner.nextLine();
                        System.out.println(String.format("%-20s %-20s %-20s", "Book Title", "Student Name", "Return Date"));
                        libraryService.listBooksByUsn(sUsn).forEach(i ->
                                System.out.println(String.format("%-20s %-20s %-20s",
                                        i.getIssueBook().getTitle(), i.getIssueStudent().getName(), i.getReturnDate())));
                        break;

                    case "8":
                        System.out.println("Exiting...");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void printBookHeader() {
        System.out.println(String.format("%-20s %-20s %-15s %-10s", "Book ISBN", "Book Title", "Category", "No of Books"));
    }

    private void printBook(Book b) {
        System.out.println(String.format("%-20s %-20s %-15s %-10d", b.getIsbn(), b.getTitle(), b.getCategory(), b.getQuantity()));
    }
}
