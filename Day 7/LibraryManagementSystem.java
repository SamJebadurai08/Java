class Book {
    String isbn;
    String title;
    String author;

    static int totalBooks = 0;

    static {
        System.out.println("Library book management system is ready.");
    }

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    void display() {
        System.out.println("ISBN: " + isbn
                + ", Title: " + title
                + ", Author: " + author);
    }

    static int getTotalBooks() {
        return totalBooks;
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Book b1 = new Book("ISBN101", "Java Basics", "Ravi");
        Book b2 = new Book("ISBN102", "Python Guide", "Meena");
        Book b3 = new Book("ISBN103", "Data Structures", "Kumar");

        b1.display();
        b2.display();
        b3.display();

        System.out.println("Total books: " + Book.getTotalBooks());
    }
}