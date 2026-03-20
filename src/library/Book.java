package library;

// =============================================================
// Book.java
// Demonstrates: ABSTRACTION (abstract class), ENCAPSULATION
//               (private fields + getters/setters),
//               INHERITANCE (subclasses extend this)
// =============================================================

/**
 * Abstract base class representing a general library item.
 * Using abstraction to define a common structure for all item types.
 */
abstract class LibraryItem {

    // --- Encapsulation: private fields, accessed via getters/setters ---
    private String itemId;
    private String title;
    private boolean available;

    // Constructor
    public LibraryItem(String itemId, String title) {
        this.itemId    = itemId;
        this.title     = title;
        this.available = true; // all items start as available
    }

    // --- Abstract method: each subclass MUST implement this ---
    // This is POLYMORPHISM - different display behaviour per subclass
    public abstract String getDetails();

    // --- Getters and Setters (Encapsulation) ---
    public String getItemId()            { return itemId; }
    public String getTitle()             { return title; }
    public boolean isAvailable()         { return available; }
    public void setAvailable(boolean av) { this.available = av; }
    public void setTitle(String title)   { this.title = title; }
}


// =============================================================
// Book class extends LibraryItem  →  INHERITANCE
// =============================================================
public class Book extends LibraryItem {

    // Extra fields specific to a Book
    private String author;
    private String genre;
    private int    year;

    // ---------------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------------
    public Book(String bookId, String title, String author,
                String genre, int year) {
        super(bookId, title);        // call parent constructor (INHERITANCE)
        this.author = author;
        this.genre  = genre;
        this.year   = year;
    }

    // ---------------------------------------------------------------
    // Implement abstract method from LibraryItem  →  POLYMORPHISM
    // ---------------------------------------------------------------
    @Override
    public String getDetails() {
        return String.format(
            "ID: %-8s | Title: %-30s | Author: %-20s | Genre: %-12s | Year: %d | Status: %s",
            getItemId(), getTitle(), author, genre, year,
            isAvailable() ? "Available" : "Borrowed"
        );
    }

    // ---------------------------------------------------------------
    // Getters and Setters  →  ENCAPSULATION
    // ---------------------------------------------------------------
    public String getAuthor()          { return author; }
    public String getGenre()           { return genre; }
    public int    getYear()            { return year; }
    public void   setAuthor(String a)  { this.author = a; }
    public void   setGenre(String g)   { this.genre  = g; }
    public void   setYear(int y)       { this.year   = y; }
}


// =============================================================
// EBook class extends Book  →  MULTI-LEVEL INHERITANCE
// Shows that the design can be extended (Scalability)
// =============================================================
class EBook extends Book {

    private String fileFormat;   // e.g. PDF, EPUB
    private double fileSizeMB;

    public EBook(String bookId, String title, String author,
                 String genre, int year,
                 String fileFormat, double fileSizeMB) {
        super(bookId, title, author, genre, year);
        this.fileFormat = fileFormat;
        this.fileSizeMB = fileSizeMB;
    }

    // POLYMORPHISM: overrides getDetails() with extra eBook info
    @Override
    public String getDetails() {
        return super.getDetails()
               + String.format(" | Format: %s (%.1f MB)", fileFormat, fileSizeMB);
    }

    public String getFileFormat()       { return fileFormat; }
    public double getFileSizeMB()       { return fileSizeMB; }
}
