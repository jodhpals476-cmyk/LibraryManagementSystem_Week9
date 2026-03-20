package library;

// =============================================================
// Transaction.java
// Demonstrates: ENCAPSULATION (private fields)
//               Association between Book and Member
//               Overdue detection using date arithmetic
// =============================================================

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Represents a single borrow/return transaction.
 * Links a Member to a Book with borrow and return dates.
 */
public class Transaction {

    // --- Private fields  →  ENCAPSULATION ---
    private String      transactionId;
    private Book        book;          // Association: Transaction uses Book
    private Member      member;        // Association: Transaction uses Member
    private LocalDate   borrowDate;
    private LocalDate   dueDate;       // expected return date (14 days after borrow)
    private LocalDate   returnDate;    // actual return date (null if not returned yet)
    private boolean     returned;

    private static final int LOAN_PERIOD_DAYS = 14;  // 2-week loan period

    // ---------------------------------------------------------------
    // Constructor – called when a book is borrowed
    // ---------------------------------------------------------------
    public Transaction(String transactionId, Book book, Member member) {
        this.transactionId = transactionId;
        this.book          = book;
        this.member        = member;
        this.borrowDate    = LocalDate.now();
        this.dueDate       = borrowDate.plusDays(LOAN_PERIOD_DAYS);
        this.returnDate    = null;
        this.returned      = false;
    }

    // ---------------------------------------------------------------
    // Called when the book is returned
    // ---------------------------------------------------------------
    public void processReturn() {
        this.returnDate = LocalDate.now();
        this.returned   = true;
    }

    // ---------------------------------------------------------------
    // Overdue check
    // ---------------------------------------------------------------
    public boolean isOverdue() {
        if (returned) return false;                    // returned on time
        return LocalDate.now().isAfter(dueDate);       // past due date
    }

    /**
     * Returns how many days overdue (0 if not overdue or returned).
     */
    public long getDaysOverdue() {
        if (!isOverdue()) return 0;
        return ChronoUnit.DAYS.between(dueDate, LocalDate.now());
    }

    // ---------------------------------------------------------------
    // Display formatted transaction details
    // ---------------------------------------------------------------
    public String getDetails() {
        String status;
        if (returned) {
            status = "Returned on " + returnDate;
        } else if (isOverdue()) {
            status = "OVERDUE by " + getDaysOverdue() + " day(s)!";
        } else {
            long daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
            status = "Active | " + daysLeft + " day(s) remaining";
        }

        return String.format(
            "TxnID: %-6s | Book: %-25s | Member: %-20s | Borrowed: %s | Due: %s | %s",
            transactionId,
            book.getTitle(),
            member.getName(),
            borrowDate,
            dueDate,
            status
        );
    }

    // ---------------------------------------------------------------
    // Getters  →  ENCAPSULATION
    // ---------------------------------------------------------------
    public String    getTransactionId() { return transactionId; }
    public Book      getBook()          { return book; }
    public Member    getMember()        { return member; }
    public LocalDate getBorrowDate()    { return borrowDate; }
    public LocalDate getDueDate()       { return dueDate; }
    public LocalDate getReturnDate()    { return returnDate; }
    public boolean   isReturned()       { return returned; }
}
