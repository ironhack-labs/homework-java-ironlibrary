package com.ironhack.ironlibrary.console;

import com.ironhack.ironlibrary.entity.Author;
import com.ironhack.ironlibrary.entity.Book;
import com.ironhack.ironlibrary.entity.Issue;
import com.ironhack.ironlibrary.service.LibraryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class LibraryMenu implements CommandLineRunner {

    private final LibraryService libraryService;

    public LibraryMenu(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> addBook(scanner);
                    case 2 -> searchByTitle(scanner);
                    case 3 -> searchByCategory(scanner);
                    case 4 -> searchByAuthor(scanner);
                    case 5 -> listAllBooks();
                    case 6 -> issueBook(scanner);
                    case 7 -> listBooksByUsn(scanner);
                    case 8 -> {
                        System.out.println("Exiting application...");
                        running = false;
                    }
                    default -> System.out.println("Invalid option. Please try again.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("===== Library Management System =====");
        System.out.println("1. Add a book");
        System.out.println("2. Search book by title");
        System.out.println("3. Search book by category");
        System.out.println("4. Search book by author");
        System.out.println("5. List all books along with author");
        System.out.println("6. Issue book to student");
        System.out.println("7. List books by usn");
        System.out.println("8. Exit");
    }

    private void addBook(Scanner scanner) {
        System.out.print("Enter isbn : ");
        String isbn = scanner.nextLine();

        System.out.print("Enter title : ");
        String title = scanner.nextLine();

        System.out.print("Enter category : ");
        String category = scanner.nextLine();

        System.out.print("Enter Author name : ");
        String authorName = scanner.nextLine();

        System.out.print("Enter Author mail : ");
        String authorEmail = scanner.nextLine();

        System.out.print("Enter number of books : ");
        int quantity = Integer.parseInt(scanner.nextLine());

        libraryService.addBook(isbn, title, category, authorName, authorEmail, quantity);
        System.out.println("Book and author added successfully.");
    }

    private void searchByTitle(Scanner scanner) {
        System.out.print("Enter title : ");
        String title = scanner.nextLine();

        List<Book> books = libraryService.searchBookByTitle(title);

        System.out.println("Book ISBN\t\tBook Title\t\tCategory\tNo of Books");
        for (Book book : books) {
            System.out.println(book.getIsbn() + "\t" + book.getTitle() + "\t" + book.getCategory() + "\t" + book.getQuantity());
        }
    }

    private void searchByCategory(Scanner scanner) {
        System.out.print("Enter category : ");
        String category = scanner.nextLine();

        List<Book> books = libraryService.searchBookByCategory(category);

        System.out.println("Book ISBN\t\tBook Title\t\tCategory\tNo of Books");
        for (Book book : books) {
            System.out.println(book.getIsbn() + "\t" + book.getTitle() + "\t" + book.getCategory() + "\t" + book.getQuantity());
        }
    }

    private void searchByAuthor(Scanner scanner) {
        System.out.print("Enter name : ");
        String name = scanner.nextLine();

        List<Author> authors = libraryService.searchBookByAuthor(name);

        System.out.println("Book ISBN\t\tBook Title\t\tCategory\tNo of Books");
        for (Author author : authors) {
            Book book = author.getAuthorBook();
            System.out.println(book.getIsbn() + "\t" + book.getTitle() + "\t" + book.getCategory() + "\t" + book.getQuantity());
        }
    }

    private void listAllBooks() {
        List<Author> authors = libraryService.listAllBooksWithAuthors();

        System.out.println("Book ISBN\t\tBook Title\t\tCategory\tNo of Books\tAuthor name\tAuthor mail");
        for (Author author : authors) {
            Book book = author.getAuthorBook();
            System.out.println(book.getIsbn() + "\t" + book.getTitle() + "\t" + book.getCategory() + "\t" + book.getQuantity()
                    + "\t" + author.getName() + "\t" + author.getEmail());
        }
    }

    private void issueBook(Scanner scanner) {
        System.out.print("Enter usn : ");
        String usn = scanner.nextLine();

        System.out.print("Enter name : ");
        String name = scanner.nextLine();

        System.out.print("Enter book ISBN : ");
        String isbn = scanner.nextLine();

        Issue issue = libraryService.issueBookToStudent(usn, name, isbn);
        System.out.println("Book issued. Return date : " + issue.getReturnDate());
    }

    private void listBooksByUsn(Scanner scanner) {
        System.out.print("Enter usn : ");
        String usn = scanner.nextLine();

        List<Issue> issues = libraryService.listBooksByUsn(usn);

        System.out.println("Book Title\t\tStudent Name\t\tReturn date");
        for (Issue issue : issues) {
            System.out.println(issue.getIssueBook().getTitle() + "\t" +
                    issue.getIssueStudent().getName() + "\t" +
                    issue.getReturnDate());
        }
    }
}