import java.util.*;

// -------- Book Class --------
class Book {
    String title;
    String author;
    String isbn;
    boolean available;

    Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = true;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Availability: " + (available ? "Available" : "Borrowed"));
        System.out.println("--------------------");
    }
}

// -------- Library Class --------
class Library {
    List<Book> books = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    void searchBook(String key) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(key) || b.author.equalsIgnoreCase(key)) {
                b.display();
                return;
            }
        }
        System.out.println("Book not found.");
    }

    void borrowBook(String key) {
        for (Book b : books) {
            if ((b.title.equalsIgnoreCase(key) || b.author.equalsIgnoreCase(key)) && b.available) {
                b.available = false;
                System.out.println("Book borrowed successfully!");
                return;
            }
        }
        System.out.println("Book not available.");
    }

    void returnBook(String key) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(key) || b.author.equalsIgnoreCase(key)) {
                b.available = true;
                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("Book not found.");
    }

    void listAvailableBooks() {
        System.out.println("\nAvailable Books:");
        for (Book b : books) {
            if (b.available) {
                b.display();
            }
        }
    }
}

// -------- Main Class --------
public class upload {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;

        while (true) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. List Available Books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter book author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter book ISBN: ");
                    String isbn = sc.nextLine();
                    library.addBook(new Book(title, author, isbn));
                    break;

                case 2:
                    System.out.print("Enter book title or author: ");
                    library.searchBook(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Enter book title or author to borrow: ");
                    library.borrowBook(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter book title or author to return: ");
                    library.returnBook(sc.nextLine());
                    break;

                case 5:
                    library.listAvailableBooks();
                    break;

                case 6:
                    System.out.println("Exit");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
