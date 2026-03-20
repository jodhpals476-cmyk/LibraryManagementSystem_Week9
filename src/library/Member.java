package library;

// =============================================================
// Member.java
// Demonstrates: ENCAPSULATION (private fields + getters/setters)
//               INHERITANCE  (Student and Staff extend Member)
//               POLYMORPHISM (getDetails() overridden)
//               ABSTRACTION  (abstract base method)
// =============================================================

/**
 * Abstract base class for all library members.
 * Abstraction: defines the structure without full implementation.
 */
abstract class Person {

    private String personId;
    private String name;
    private String contactEmail;

    public Person(String personId, String name, String contactEmail) {
        this.personId     = personId;
        this.name         = name;
        this.contactEmail = contactEmail;
    }

    // Abstract – every Person subtype must provide their own description
    public abstract String getMemberType();

    // Getters / Setters  →  ENCAPSULATION
    public String getPersonId()                { return personId; }
    public String getName()                    { return name; }
    public String getContactEmail()            { return contactEmail; }
    public void   setName(String name)         { this.name = name; }
    public void   setContactEmail(String e)    { this.contactEmail = e; }
}


// =============================================================
// Member extends Person  →  INHERITANCE
// =============================================================
public class Member extends Person {

    private String phone;
    private int    booksBorrowed;   // running count of total borrows
    private static final int MAX_BOOKS = 3;  // borrow limit

    // ---------------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------------
    public Member(String memberId, String name,
                  String contactEmail, String phone) {
        super(memberId, name, contactEmail);   // INHERITANCE
        this.phone         = phone;
        this.booksBorrowed = 0;
    }

    // ---------------------------------------------------------------
    // Abstract method implementation  →  POLYMORPHISM
    // ---------------------------------------------------------------
    @Override
    public String getMemberType() {
        return "General Member";
    }

    // ---------------------------------------------------------------
    // Display details
    // ---------------------------------------------------------------
    public String getDetails() {
        return String.format(
            "ID: %-8s | Name: %-20s | Email: %-25s | Phone: %-15s | Type: %-15s | Books Borrowed: %d",
            getPersonId(), getName(), getContactEmail(),
            phone, getMemberType(), booksBorrowed
        );
    }

    // ---------------------------------------------------------------
    // Borrow logic helpers
    // ---------------------------------------------------------------
    public boolean canBorrow() {
        return booksBorrowed < MAX_BOOKS;
    }

    public void incrementBorrowCount() { booksBorrowed++; }
    public void decrementBorrowCount() {
        if (booksBorrowed > 0) booksBorrowed--;
    }

    // Getters / Setters  →  ENCAPSULATION
    public String getPhone()               { return phone; }
    public int    getBooksBorrowed()       { return booksBorrowed; }
    public void   setPhone(String p)       { this.phone = p; }
    public int    getMaxBooks()            { return MAX_BOOKS; }
}


// =============================================================
// StudentMember extends Member  →  INHERITANCE
// POLYMORPHISM: overrides getMemberType()
// =============================================================
class StudentMember extends Member {

    private String studentCourse;

    public StudentMember(String memberId, String name,
                         String email, String phone, String course) {
        super(memberId, name, email, phone);
        this.studentCourse = course;
    }

    @Override
    public String getMemberType() {
        return "Student (" + studentCourse + ")";
    }
}


// =============================================================
// StaffMember extends Member  →  INHERITANCE
// Staff get a higher borrow limit – demonstrates extensibility
// =============================================================
class StaffMember extends Member {

    private String department;

    public StaffMember(String memberId, String name,
                       String email, String phone, String department) {
        super(memberId, name, email, phone);
        this.department = department;
    }

    @Override
    public String getMemberType() {
        return "Staff - " + department;
    }
}
