// //Project Title: Library Management System
// Project Description:
// The Library Management System project aims to create a Java-based application that facilitates efficient management of books in a library. It utilizes core concepts of object-oriented programming, focusing on classes and objects. Each book in the library is represented as an object of the Book class, encapsulating details such as title, author, ISBN, and availability. Users can perform various operations such as adding, searching, borrowing, returning, and listing available books.

// Functional Requirements:
// Add Book: Users can add a new book to the library by providing its title, author, and ISBN. Each book is assigned a unique identifier and marked as available.

// Search Book: Users can search for a book in the library by entering its title or author. The system displays the details of the matching book if found.

// Borrow Book: Users can borrow a book by specifying its title or author. If the book is available, it is marked as borrowed, and its status changes to unavailable.

// Return Book: Users can return a borrowed book by specifying its title or author. If the book is marked as borrowed, its status changes to available.

// List Available Books: Users can view a list of all available books in the library, displaying their details such as title, author, ISBN, and availability.

// Technical Specifications:
// Language: Java
// Concepts Utilized:
// Classes and Objects: Primary focus for encapsulating book details and operations.
// Development Environment: Any Java IDE (e.g., Eclipse, IntelliJ IDEA, or NetBeans)
// Book Class Design:
// Attributes:
// String title: Title of the book.
// String author: Author of the book.
// String isbn: ISBN (International Standard Book Number) of the book.
// boolean available: Indicates the availability of the book (true for available, false for borrowed).
// Methods:
// Constructors, getters, and setters for each attribute.
// Method to display book details (getDetails()).
// Methods to check availability (checkAvailability()), borrow (borrowBook()), and return (returnBook()) the book.
// Library Class Design:
// Attributes:
// List<Book> books: List to store all books in the library.
// Methods:
// Method to add a book (addBook()).
// Method to search for a book (searchBook()).
// Methods to borrow (borrowBook()) and return (returnBook()) a book.
// Method to list available books (listAvailableBooks()).
// Submission Instruction : upload .java file of the project.



import java.util.*;

// Main class
public class Source {
    public static void main(String[] args) {

        Library library = new Library();

        // Add books
        library.addBook(new Book("Java Basics", "xyz", "101"));
        library.addBook(new Book("Python Guide", "abc", "102"));

        // List available books
        library.listAvailableBooks();

        // Borrow a book
        library.borrowBook("Java Basics");

        // List available books again
        library.listAvailableBooks();

        // Return the book
        library.returnBook("Java Basics");

        // List available books again
        library.listAvailableBooks();
    }
}

// -------- Book Class --------
class Book {
    String title;
    String author;
    String isbn;
    boolean available;

    // Constructor
    Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = true;
    }

    void display() {
        System.out.println(title + " | " + author + " | ISBN: " + isbn +
                " | Available: " + available);
    }

    void borrowBook() {
        available = false;
    }

    void returnBook() {
        available = true;
    }
}

// -------- Library Class --------
class Library {
    List<Book> books = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.title);
    }

    void borrowBook(String title) {
        for (Book book : books) {
            if (book.title.equals(title) && book.available) {
                book.borrowBook();
                System.out.println("Book borrowed: " + title);
                return;
            }
        }
        System.out.println("Book not available.");
    }

    void returnBook(String title) {
        for (Book book : books) {
            if (book.title.equals(title)) {
                book.returnBook();
                System.out.println("Book returned: " + title);
                return;
            }
        }
        System.out.println("Book not found.");
    }

    void listAvailableBooks() {
        System.out.println("\nAvailable Books:");
        for (Book book : books) {
            if (book.available) {
                book.display();
            }
        }
    }
}
