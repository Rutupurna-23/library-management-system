import dao.BookDAO;
import model.Book;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final BookDAO bookDAO = new BookDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. View all books");
            System.out.println("2. Add a book");
            System.out.println("3. Search books");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1": printBooks(bookDAO.getAllBooks()); break;
                    case "2": addBook(); break;
                    case "3": searchBooks(); break;
                    case "0": System.out.println("Goodbye!"); return;
                    default: System.out.println("Invalid choice, try again.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static void printBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        System.out.printf("%-4s %-30s %-22s %-20s %s%n", "ID", "TITLE", "AUTHOR", "CATEGORY", "AVAILABLE");
        System.out.println("-".repeat(90));
        for (Book b : books) {
            System.out.println(b);
        }
    }

    private static void addBook() throws SQLException {
        System.out.print("Title: ");
        String title = sc.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }
        System.out.print("Author: ");
        String author = sc.nextLine().trim();
        System.out.print("Category: ");
        String category = sc.nextLine().trim();
        System.out.print("Number of copies: ");
        int copies;
        try {
            copies = Integer.parseInt(sc.nextLine().trim());
            if (copies <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("Copies must be a positive number.");
            return;
        }

        if (bookDAO.addBook(new Book(title, author, category, copies))) {
            System.out.println("Book added successfully!");
        }
    }

    private static void searchBooks() throws SQLException {
        System.out.print("Enter title or author keyword: ");
        printBooks(bookDAO.searchBooks(sc.nextLine().trim()));
    }
}
