package library;

// =============================================================
// Library.java
// Demonstrates: SINGLETON Design Pattern
//               Aggregation (Library contains Books, Members,
//               Transactions via ArrayLists)
//               ENCAPSULATION (private lists, public methods)
// =============================================================

import java.util.ArrayList;

/**
 * Library class – the central manager for the entire system.
 *
 * SINGLETON PATTERN:
 *   - Only ONE instance of Library can ever exist.
 *   - Achieved by: private constructor + private static instance
 *     + public static getInstance() method.
 *   - Prevents data inconsistencies from multiple Library objects.
 */
public class Library {

    // ---------------------------------------------------------------
    // SINGLETON: single static instance (created once, reused always)
    // ---------------------------------------------------------------
    private static Library instance = null;

    // ---------------------------------------------------------------
    // Aggregation: Library "has" collections of Books, Members, Txns
    // ArrayList is used for dynamic, resizable storage
    // ---------------------------------------------------------------
    private ArrayList<Book>        books;
    private ArrayList<Member>      members;
    private ArrayList<Transaction> transactions;

    // Auto-incrementing ID counters
    private int bookIdCounter;
    private int memberIdCounter;
    private int transactionIdCounter;

    // ---------------------------------------------------------------
    // PRIVATE constructor  →  prevents external instantiation
    // This enforces the Singleton pattern
    // ---------------------------------------------------------------
    private Library() {
        books               = new ArrayList<>();
        members             = new ArrayList<>();
        transactions        = new ArrayList<>();
        bookIdCounter       = 1;
        memberIdCounter     = 1;
        transactionIdCounter = 1;
    }

    // ---------------------------------------------------------------
    // SINGLETON: public access point
    // If instance doesn't exist yet, create it.  Otherwise return it.
    // ---------------------------------------------------------------
    public static Library getInstance() {
        if (instance == null) {
            instance = new Library();
        }
        return instance;
    }

    // ==============================================================
    //  BOOK MANAGEMENT
    // ==============================================================

    /**
     * Add a new physical Book to the library.
     */
    public void addBook(String title, String author,
                        String genre, int year) {
        String id = "B" + String.format("%03d", bookIdCounter++);
        books.add(new Book(id, title, author, genre, year));
        System.out.println("\n[SUCCESS] Book added! Assigned ID: " + id);
    }

    /**
     * Add an EBook to the library.
     */
    public void addEBook(String title, String author, String genre,
                         int year, String format, double sizeMB) {
        String id = "E" + String.format("%03d", bookIdCounter++);
        books.add(new EBook(id, title, author, genre, year, format, sizeMB));
        System.out.println("\n[SUCCESS] EBook added! Assigned ID: " + id);
    }

    /**
     * Display all books in the library.
     */
    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("\n[INFO] No books found in the library.");
            return;
        }
        System.out.println("\n========== ALL BOOKS (" + books.size() + " total) ==========");
        // POLYMORPHISM: getDetails() behaves differently for Book vs EBook
        for (Book b : books) {
            System.out.println(b.getDetails());
        }
    }

    /**
     * Search books by title (case-insensitive partial match).
     */
    public void searchBookByTitle(String keyword) {
        System.out.println("\n========== SEARCH RESULTS: \"" + keyword + "\" ==========");
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(b.getDetails());
                found = true;
            }
        }
        if (!found) System.out.println("[INFO] No books found matching: " + keyword);
    }

    /**
     * Search books by author (case-insensitive partial match).
     */
    public void searchBookByAuthor(String author) {
        System.out.println("\n========== SEARCH BY AUTHOR: \"" + author + "\" ==========");
        boolean found = false;
        for (Book b : books) {
            if (b.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                System.out.println(b.getDetails());
                found = true;
            }
        }
        if (!found) System.out.println("[INFO] No books found by: " + author);
    }

    /**
     * Update book details by Book ID.
     */
    public void updateBook(String bookId, String newTitle,
                           String newAuthor, String newGenre, int newYear) {
        Book book = findBookById(bookId);
        if (book == null) {
            System.out.println("\n[ERROR] Book ID not found: " + bookId);
            return;
        }
        book.setTitle(newTitle);
        book.setAuthor(newAuthor);
        book.setGenre(newGenre);
        book.setYear(newYear);
        System.out.println("\n[SUCCESS] Book updated successfully.");
    }

    /**
     * Delete a book (only if not currently borrowed).
     */
    public void deleteBook(String bookId) {
        Book book = findBookById(bookId);
        if (book == null) {
            System.out.println("\n[ERROR] Book ID not found: " + bookId);
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("\n[ERROR] Cannot delete – book is currently borrowed.");
            return;
        }
        books.remove(book);
        System.out.println("\n[SUCCESS] Book deleted: " + book.getTitle());
    }

    // ==============================================================
    //  MEMBER MANAGEMENT
    // ==============================================================

    /**
     * Register a general Member.
     */
    public void registerMember(String name, String email, String phone) {
        String id = "M" + String.format("%03d", memberIdCounter++);
        members.add(new Member(id, name, email, phone));
        System.out.println("\n[SUCCESS] Member registered! Assigned ID: " + id);
    }

    /**
     * Register a Student Member.
     */
    public void registerStudentMember(String name, String email,
                                      String phone, String course) {
        String id = "M" + String.format("%03d", memberIdCounter++);
        members.add(new StudentMember(id, name, email, phone, course));
        System.out.println("\n[SUCCESS] Student member registered! Assigned ID: " + id);
    }

    /**
     * Display all registered members.
     */
    public void viewAllMembers() {
        if (members.isEmpty()) {
            System.out.println("\n[INFO] No members registered.");
            return;
        }
        System.out.println("\n========== ALL MEMBERS (" + members.size() + " total) ==========");
        // POLYMORPHISM: getMemberType() differs for Member, StudentMember, StaffMember
        for (Member m : members) {
            System.out.println(m.getDetails());
        }
    }

    /**
     * Update member contact details.
     */
    public void updateMember(String memberId, String newName,
                             String newEmail, String newPhone) {
        Member member = findMemberById(memberId);
        if (member == null) {
            System.out.println("\n[ERROR] Member ID not found: " + memberId);
            return;
        }
        member.setName(newName);
        member.setContactEmail(newEmail);
        member.setPhone(newPhone);
        System.out.println("\n[SUCCESS] Member details updated.");
    }

    /**
     * Delete a member (only if no active borrows).
     */
    public void deleteMember(String memberId) {
        Member member = findMemberById(memberId);
        if (member == null) {
            System.out.println("\n[ERROR] Member ID not found: " + memberId);
            return;
        }
        if (member.getBooksBorrowed() > 0) {
            System.out.println("\n[ERROR] Cannot delete – member has unreturned books.");
            return;
        }
        members.remove(member);
        System.out.println("\n[SUCCESS] Member deleted: " + member.getName());
    }

    // ==============================================================
    //  BORROWING & RETURNING
    // ==============================================================

    /**
     * Borrow a book: validates book availability and member borrow limit.
     */
    public void borrowBook(String bookId, String memberId) {
        Book   book   = findBookById(bookId);
        Member member = findMemberById(memberId);

        // --- Validation checks ---
        if (book == null) {
            System.out.println("\n[ERROR] Book ID not found: " + bookId);
            return;
        }
        if (member == null) {
            System.out.println("\n[ERROR] Member ID not found: " + memberId);
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("\n[ERROR] Book is currently not available for borrowing.");
            return;
        }
        if (!member.canBorrow()) {
            System.out.println("\n[ERROR] Member has reached the maximum borrow limit ("
                               + member.getMaxBooks() + " books).");
            return;
        }

        // --- Create transaction and update statuses ---
        String txnId = "T" + String.format("%03d", transactionIdCounter++);
        Transaction txn = new Transaction(txnId, book, member);
        transactions.add(txn);

        book.setAvailable(false);             // mark book as borrowed
        member.incrementBorrowCount();        // update member borrow count

        System.out.println("\n[SUCCESS] Book borrowed successfully!");
        System.out.println("  Transaction ID : " + txnId);
        System.out.println("  Book           : " + book.getTitle());
        System.out.println("  Member         : " + member.getName());
        System.out.println("  Borrow Date    : " + txn.getBorrowDate());
        System.out.println("  Due Date       : " + txn.getDueDate());
    }

    /**
     * Return a book using the Transaction ID.
     */
    public void returnBook(String transactionId) {
        Transaction txn = findTransactionById(transactionId);

        if (txn == null) {
            System.out.println("\n[ERROR] Transaction ID not found: " + transactionId);
            return;
        }
        if (txn.isReturned()) {
            System.out.println("\n[ERROR] This book has already been returned.");
            return;
        }

        // --- Process return ---
        txn.processReturn();
        txn.getBook().setAvailable(true);       // book is now available again
        txn.getMember().decrementBorrowCount(); // reduce member's borrow count

        System.out.println("\n[SUCCESS] Book returned successfully!");
        System.out.println("  Book    : " + txn.getBook().getTitle());
        System.out.println("  Member  : " + txn.getMember().getName());
        System.out.println("  Returned: " + txn.getReturnDate());

        // Notify if return was late
        if (txn.getReturnDate().isAfter(txn.getDueDate())) {
            long daysLate = java.time.temporal.ChronoUnit.DAYS.between(
                                txn.getDueDate(), txn.getReturnDate());
            System.out.println("  [NOTE] Book was returned " + daysLate + " day(s) late.");
        }
    }

    // ==============================================================
    //  TRANSACTION VIEWS
    // ==============================================================

    /**
     * Display all transactions (active + returned).
     */
    public void viewAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("\n[INFO] No transactions on record.");
            return;
        }
        System.out.println("\n========== ALL TRANSACTIONS (" + transactions.size() + " total) ==========");
        for (Transaction t : transactions) {
            System.out.println(t.getDetails());
        }
    }

    /**
     * Display only currently active (not yet returned) borrows.
     */
    public void viewActiveTransactions() {
        System.out.println("\n========== ACTIVE BORROWS ==========");
        boolean found = false;
        for (Transaction t : transactions) {
            if (!t.isReturned()) {
                System.out.println(t.getDetails());
                found = true;
            }
        }
        if (!found) System.out.println("[INFO] No active borrows at the moment.");
    }

    /**
     * Display all overdue books.
     */
    public void viewOverdueBooks() {
        System.out.println("\n========== OVERDUE BOOKS ==========");
        boolean found = false;
        for (Transaction t : transactions) {
            if (t.isOverdue()) {
                System.out.println(t.getDetails());
                found = true;
            }
        }
        if (!found) System.out.println("[INFO] No overdue books.");
    }

    // ==============================================================
    //  HELPER FINDER METHODS (private – internal use only)
    // ==============================================================

    /** Find a Book by its ID. Returns null if not found. */
    public Book findBookById(String id) {
        for (Book b : books) {
            if (b.getItemId().equalsIgnoreCase(id)) return b;
        }
        return null;
    }

    /** Find a Member by their ID. Returns null if not found. */
    public Member findMemberById(String id) {
        for (Member m : members) {
            if (m.getPersonId().equalsIgnoreCase(id)) return m;
        }
        return null;
    }

    /** Find a Transaction by its ID. Returns null if not found. */
    private Transaction findTransactionById(String id) {
        for (Transaction t : transactions) {
            if (t.getTransactionId().equalsIgnoreCase(id)) return t;
        }
        return null;
    }

    // ==============================================================
    //  SAMPLE DATA LOADER (for demo purposes / testing)
    // ==============================================================

    /**
     * Loads a small set of sample books and members so the system
     * has data to demonstrate without manual entry.
     */
    public void loadSampleData() {
        // Sample Books
        addBook("Clean Code",         "Robert C. Martin", "Technology", 2008);
        addBook("The Great Gatsby",   "F. Scott Fitzgerald", "Fiction",  1925);
        addBook("Introduction to Algorithms", "Thomas H. Cormen", "Technology", 2009);
        addBook("1984",               "George Orwell",     "Fiction",   1949);
        addEBook("Java: The Complete Reference", "Herbert Schildt",
                 "Technology", 2021, "PDF", 12.5);

        // Sample Members
        registerStudentMember("Alice Johnson", "alice@uni.ac.uk",
                              "07700111222", "Computer Science");
        registerStudentMember("Bob Smith",     "bob@uni.ac.uk",
                              "07700333444", "Information Technology");
        registerMember("Carol White", "carol@email.com", "07700555666");

        System.out.println("\n[INFO] Sample data loaded successfully.");
    }
}
