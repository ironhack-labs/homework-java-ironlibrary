package org.example.ironlibrary;

import org.example.ironlibrary.model.Author;
import org.example.ironlibrary.model.Book;
import org.example.ironlibrary.model.Issue;
import org.example.ironlibrary.model.Student;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class LibApp {
    static List<Book> books = new ArrayList<>();
    static List<Author> authors = new ArrayList<>();
    static List<Issue> issues = new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add a book");
            System.out.println("2. Search by title");
            System.out.println("3. Search by category");
            System.out.println("4. Search by author");
            System.out.println("5. List all books with author");
            System.out.println("6. Issue book");
            System.out.println("7. List books by usn");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addBook(sc);
                case 2 -> searchByTitle(sc);
                case 3 -> searchByCategory(sc);
                case 4 -> searchByAuthor(sc);
                case 5 -> listAllBooks();
                case 6 -> issueBook(sc);
                case 7 -> listByUSN(sc);
                case 8 -> System.exit(0);
                default -> System.out.println("Wrong choice!");
            }
        }

    }

    static void addBook(Scanner sc) {
        System.out.print("Enter isbn: ");
        String isbn = sc.nextLine();

        System.out.print("Enter title: ");
        String title = sc.nextLine();

        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter Author name: ");
        String authorName = sc.nextLine();

        System.out.print("Enter Author mail: ");
        String email = sc.nextLine();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        Book book = new Book(isbn, title, category, qty);
        books.add(book);

        Author author = new Author(authorName, email, book);
        authors.add(author);

        System.out.println("Book added!");
    }

    static void searchByTitle(Scanner sc) {
        System.out.print("Enter title: ");
        String title = sc.nextLine();

        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println(b.getIsbn() + " | " + b.getTitle() + " | " + b.getCategory() + " | " + b.getQuantity());
            }
        }
    }


    static void searchByCategory(Scanner sc) {
        System.out.print("Enter category: ");
        String category = sc.nextLine();

        for (Book b : books) {
            if (b.getCategory().equalsIgnoreCase(category)) {
                System.out.println(b.getTitle());
            }
        }
    }
    static void searchByAuthor(Scanner sc) {
        System.out.print("Enter author name: ");
        String name = sc.nextLine();

        for (Author a : authors) {
            if (a.getName().equalsIgnoreCase(name)) {
                Book b = a.getAuthorBook();
                System.out.println(b.getTitle());
            }
        }
    }

    static void listAllBooks() {
        for (Author a : authors) {
            Book b = a.getAuthorBook();
            System.out.println(
                    b.getIsbn() + " | " +
                            b.getTitle() + " | " +
                            b.getCategory() + " | " +
                            b.getQuantity() + " | " +
                            a.getName() + " | " +
                            a.getEmail()
            );
        }
    }
    static void issueBook(Scanner sc) {
        System.out.print("Enter usn: ");
        String usn = sc.nextLine();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        Student student = new Student(usn, name);

        System.out.print("Enter book ISBN: ");
        String isbn = sc.nextLine();

        for (Book b : books) {
            if (b.getIsbn().equals(isbn) && b.getQuantity() > 0) {

                b.setQuantity(b.getQuantity() - 1);

                String issueDate = new Date().toString();
                String returnDate = new Date(System.currentTimeMillis() + 7L * 24 * 60 * 60 * 1000).toString();

                Issue issue = new Issue(issueDate, returnDate, student, b);
                issues.add(issue);

                System.out.println("Book issued! Return date: " + returnDate);
                return;
            }
        }

        System.out.println("Book not available!");
    }
    static void listByUSN(Scanner sc) {
        System.out.print("Enter usn: ");
        String usn = sc.nextLine();

        for (Issue i : issues) {
            if (i.getIssueStudent().getUsn().equals(usn)) {
                System.out.println(
                        i.getIssueBook().getTitle() + " | " +
                                i.getIssueStudent().getName() + " | " +
                                i.getReturnDate()
                );
            }
        }
    }

}
