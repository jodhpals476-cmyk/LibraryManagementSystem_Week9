package library;

// =============================================================
// Main.java
// Entry point for the Library Management System.
// Provides a menu-driven console interface.
// =============================================================

import java.util.Scanner;

/**
 * Main class: launches the Library Management System.
 *
 * All interactions go through the singleton Library instance.
 * The Scanner reads user input from the console.
 */
public class Main {

    // Shared scanner and library instance used throughout
    private static Scanner scanner = new Scanner(System.in);
    private static Library library = Library.getInstance(); // SINGLETON

    // ---------------------------------------------------------------
    // Entry point
    // ---------------------------------------------------------------
    public static void main(String[] args) {

        printWelcomeBanner();
        library.loadSampleData(); // pre-load demo data

        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1  -> bookMenu();
                case 2  -> memberMenu();
                case 3  -> borrowMenu();
                case 4  -> transactionMenu();
                case 0  -> { running = false; printGoodbye(); }
                default -> System.out.println("\n[ERROR] Invalid option. Please try again.");
            }
        }

        scanner.close();
    }

    // ==============================================================
    //  MAIN MENU
    // ==============================================================
    private static void printMainMenu() {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("         LIBRARY MANAGEMENT SYSTEM - MAIN MENU");
        System.out.println("=".repeat(55));
        System.out.println("  1. Book Management");
        System.out.println("  2. Member Management");
        System.out.println("  3. Borrow / Return Books");
        System.out.println("  4. View Transactions");
        System.out.println("  0. Exit");
        System.out.println("=".repeat(55));
    }

    // ==============================================================
    //  BOOK MANAGEMENT MENU
    // ==============================================================
    private static void bookMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- BOOK MANAGEMENT ---");
            System.out.println("  1. View All Books");
            System.out.println("  2. Search Book by Title");
            System.out.println("  3. Search Book by Author");
            System.out.println("  4. Add New Book");
            System.out.println("  5. Add New EBook");
            System.out.println("  6. Update Book");
            System.out.println("  7. Delete Book");
            System.out.println("  0. Back to Main Menu");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> library.viewAllBooks();

                case 2 -> {
                    String keyword = readString("Enter title keyword: ");
                    library.searchBookByTitle(keyword);
                }

                case 3 -> {
                    String author = readString("Enter author name: ");
                    library.searchBookByAuthor(author);
                }

                case 4 -> {
                    System.out.println("\n-- Add New Book --");
                    String title  = readString("  Title  : ");
                    String author = readString("  Author : ");
                    String genre  = readString("  Genre  : ");
                    int    year   = readInt   ("  Year   : ");
                    library.addBook(title, author, genre, year);
                }

                case 5 -> {
                    System.out.println("\n-- Add New EBook --");
                    String title   = readString("  Title       : ");
                    String author  = readString("  Author      : ");
                    String genre   = readString("  Genre       : ");
                    int    year    = readInt   ("  Year        : ");
                    String format  = readString("  Format (PDF/EPUB): ");
                    double size    = readDouble("  File Size MB: ");
                    library.addEBook(title, author, genre, year, format, size);
                }

                case 6 -> {
                    library.viewAllBooks();
                    System.out.println("\n-- Update Book --");
                    String id      = readString("  Enter Book ID to update: ");
                    String title   = readString("  New Title  : ");
                    String author  = readString("  New Author : ");
                    String genre   = readString("  New Genre  : ");
                    int    year    = readInt   ("  New Year   : ");
                    library.updateBook(id, title, author, genre, year);
                }

                case 7 -> {
                    library.viewAllBooks();
                    String id = readString("\n  Enter Book ID to delete: ");
                    library.deleteBook(id);
                }

                case 0 -> back = true;
                default -> System.out.println("[ERROR] Invalid option.");
            }
        }
    }

    // ==============================================================
    //  MEMBER MANAGEMENT MENU
    // ==============================================================
    private static void memberMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- MEMBER MANAGEMENT ---");
            System.out.println("  1. View All Members");
            System.out.println("  2. Register General Member");
            System.out.println("  3. Register Student Member");
            System.out.println("  4. Update Member");
            System.out.println("  5. Delete Member");
            System.out.println("  0. Back to Main Menu");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> library.viewAllMembers();

                case 2 -> {
                    System.out.println("\n-- Register General Member --");
                    String name  = readString("  Full Name : ");
                    String email = readString("  Email     : ");
                    String phone = readString("  Phone     : ");
                    library.registerMember(name, email, phone);
                }

                case 3 -> {
                    System.out.println("\n-- Register Student Member --");
                    String name   = readString("  Full Name : ");
                    String email  = readString("  Email     : ");
                    String phone  = readString("  Phone     : ");
                    String course = readString("  Course    : ");
                    library.registerStudentMember(name, email, phone, course);
                }

                case 4 -> {
                    library.viewAllMembers();
                    System.out.println("\n-- Update Member --");
                    String id    = readString("  Enter Member ID to update: ");
                    String name  = readString("  New Name  : ");
                    String email = readString("  New Email : ");
                    String phone = readString("  New Phone : ");
                    library.updateMember(id, name, email, phone);
                }

                case 5 -> {
                    library.viewAllMembers();
                    String id = readString("\n  Enter Member ID to delete: ");
                    library.deleteMember(id);
                }

                case 0 -> back = true;
                default -> System.out.println("[ERROR] Invalid option.");
            }
        }
    }

    // ==============================================================
    //  BORROW / RETURN MENU
    // ==============================================================
    private static void borrowMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- BORROW / RETURN ---");
            System.out.println("  1. Borrow a Book");
            System.out.println("  2. Return a Book");
            System.out.println("  0. Back to Main Menu");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> {
                    System.out.println("\n-- Borrow a Book --");
                    library.viewAllBooks();
                    String bookId = readString("\n  Enter Book ID   : ");
                    library.viewAllMembers();
                    String memberId = readString("\n  Enter Member ID : ");
                    library.borrowBook(bookId, memberId);
                }

                case 2 -> {
                    System.out.println("\n-- Return a Book --");
                    library.viewActiveTransactions();
                    String txnId = readString("\n  Enter Transaction ID to return: ");
                    library.returnBook(txnId);
                }

                case 0 -> back = true;
                default -> System.out.println("[ERROR] Invalid option.");
            }
        }
    }

    // ==============================================================
    //  TRANSACTION / REPORTING MENU
    // ==============================================================
    private static void transactionMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- TRANSACTIONS & REPORTS ---");
            System.out.println("  1. View All Transactions");
            System.out.println("  2. View Active Borrows Only");
            System.out.println("  3. View Overdue Books");
            System.out.println("  0. Back to Main Menu");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> library.viewAllTransactions();
                case 2 -> library.viewActiveTransactions();
                case 3 -> library.viewOverdueBooks();
                case 0 -> back = true;
                default -> System.out.println("[ERROR] Invalid option.");
            }
        }
    }

    // ==============================================================
    //  UTILITY HELPER METHODS
    // ==============================================================

    /** Read a trimmed non-empty String from the console. */
    private static String readString(String prompt) {
        System.out.print(prompt);
        String input = "";
        while (input.isBlank()) {
            input = scanner.nextLine().trim();
            if (input.isBlank()) System.out.print("  [!] Field cannot be empty. " + prompt);
        }
        return input;
    }

    /** Read an integer from the console; re-prompts on invalid input. */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid number.");
            }
        }
    }

    /** Read a double from the console; re-prompts on invalid input. */
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid decimal number.");
            }
        }
    }

    // ==============================================================
    //  VISUAL BANNERS
    // ==============================================================
    private static void printWelcomeBanner() {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("   WELCOME TO THE LIBRARY MANAGEMENT SYSTEM");
        System.out.println("   CIS096-1 | Student ID: 2527311");
        System.out.println("   Jodhpal Singh | Individual Project");
        System.out.println("=".repeat(55));
        System.out.println("  Applying OOP principles: Encapsulation,");
        System.out.println("  Inheritance, Polymorphism, Abstraction.");
        System.out.println("  Design Pattern: Singleton (Library class)");
        System.out.println("=".repeat(55));
    }

    private static void printGoodbye() {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("  Thank you for using the Library System!");
        System.out.println("  Goodbye!");
        System.out.println("=".repeat(55));
    }
}
