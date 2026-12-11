
import java.util.Scanner;

abstract class LibraryUser {
    private String name;
    private int userId;

    LibraryUser(String name, int userId) {
        this.name = name;
        this.userId = userId;
    }

    String getName() {
        return name;
    }

    int getUserId() {
        return userId;
    }

    abstract void displayUser();
}

class LibraryStudent extends LibraryUser {

    LibraryStudent(String name, int userId) {
        super(name, userId);
    }

    void displayUser() {
        System.out.println("Student Name: " + getName());
        System.out.println("Student ID: " + getUserId());
    }
}

class Book {
    private String title;
    private String author;
    private boolean available;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        available = true;
    }

    String getTitle() {
        return title;
    }

    void borrowBook() {
        if (available) {
            available = false;
            System.out.println("Book borrowed successfully!");
        } else {
            System.out.println("Book is already borrowed!");
        }
    }

    void returnBook() {
        if (!available) {
            available = true;
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("Book is already available!");
        }
    }

    void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " +
                (available ? "Available" : "Borrowed"));
    }
}

class LibraryManager {
    Book[] books = new Book[50];
    int count = 0;

    void addBook(Book b) {
        if (count < books.length) {
            books[count] = b;
            count++;
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Library is full!");
        }
    }

    void displayBooks() {
        if (count == 0) {
            System.out.println("No books available!");
        } else {
            for (int i = 0; i < count; i++) {
                System.out.println("\nBook " + (i + 1));
                books[i].displayBook();
            }
        }
    }

    void borrowBook(String title) {
        for (int i = 0; i < count; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                books[i].borrowBook();
                return;
            }
        }
        System.out.println("Book not found!");
    }

    void returnBook(String title) {
        for (int i = 0; i < count; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                books[i].returnBook();
                return;
            }
        }
        System.out.println("Book not found!");
    }
}

public class Library {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LibraryManager library = new LibraryManager();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        LibraryStudent student = new LibraryStudent(name, id);

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Display Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    library.addBook(new Book(title, author));
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book Title: ");
                    library.borrowBook(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter Book Title: ");
                    library.returnBook(sc.nextLine());
                    break;

                case 5:
                    student.displayUser();
                    break;

                case 6:
                    System.out.println("Thank you for using Library!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
