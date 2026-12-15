
abstract class LibraryItem {

    int id;
    String title;
    int year;

    static int totalItems = 0;

    // Default constructor
    LibraryItem() {
        totalItems++;
    }

    // Parameterized constructor
    LibraryItem(int id, String title, int year) {

        this.id = id;
        this.title = title;
        this.year = year;

        totalItems++;
    }

    // Copy constructor
    LibraryItem(LibraryItem item) {

        this(item.id, item.title, item.year);
    }

    void display() {

        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    abstract double lateFee(int days);
}

// Book inherits LibraryItem
class Book extends LibraryItem {

    String author;
    int pages;

    Book() {
        super();
    }

    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);

        this.author = author;
        this.pages = pages;
    }

    // Copy constructor
    Book(Book b) {

        super(b);

        this.author = b.author;
        this.pages = b.pages;
    }

    double lateFee(int days) {
        return days * 2;
    }

    void display() {

        super.display();

        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
}

// ReferenceBook inherits Book
class ReferenceBook extends Book {

    int edition;
    boolean isRestricted;

    ReferenceBook() {
        super();
    }

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean restricted) {

        super(id, title, year, author, pages);

        this.edition = edition;
        this.isRestricted = restricted;
    }

    // Copy constructor
    ReferenceBook(ReferenceBook r) {

        super(r);

        this.edition = r.edition;
        this.isRestricted = r.isRestricted;
    }

    double lateFee(int days) {

        System.out.println("Reference books cannot be borrowed.");

        return 0;
    }

    void display() {

        super.display();

        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }
}

// Magazine inherits LibraryItem
class Magazine extends LibraryItem {

    int issueNumber;
    String publisher;

    Magazine() {
        super();
    }

    Magazine(int id, String title, int year,
             int issue, String publisher) {

        super(id, title, year);

        this.issueNumber = issue;
        this.publisher = publisher;
    }

    // Copy constructor
    Magazine(Magazine m) {

        super(m);

        this.issueNumber = m.issueNumber;
        this.publisher = m.publisher;
    }

    double lateFee(int days) {
        return days * 1;
    }

    void display() {

        super.display();

        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }
}

public class LibraryManagement {

    public static void main(String[] args) {

        // Full details
        Book b1 = new Book(
            101, "Java Programming", 2025,
            "James", 500
        );

        ReferenceBook r1 = new ReferenceBook(
            102, "Java Reference", 2026,
            "John", 700, 2, true
        );

        Magazine m1 = new Magazine(
            103, "Tech World", 2025,
            10, "ABC Publications"
        );

        // Placeholder objects
        Book b2 = new Book();

        Magazine m2 = new Magazine();

        // Copy existing records
        Book b3 = new Book(b1);

        Magazine m3 = new Magazine(m1);

        // Mixed collection
        LibraryItem[] items = {
            b1, r1, m1, b2, m2, b3, m3
        };

        System.out.println("LIBRARY REPORT");

        for (LibraryItem item : items) {

            System.out.println("\n-------------------");

            item.display();

            double fee = item.lateFee(5);

            System.out.println("Late Fee: Rs." + fee);
        }

        System.out.println("\n-------------------");

        System.out.println(
            "Total Items Created: " + LibraryItem.totalItems
        );
    }
}
