package library;
import java.util.Scanner;
public class LibraryApp {
    private Library library = new Library();
    private Scanner sc = new Scanner(System.in);
    public void start() {
        int choice;
        do {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer
            switch (choice) {
                case 1 -> addBook();
                case 2 -> library.viewBooks();
                case 3 -> borrowBook();
                case 4 -> returnBook();
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }
    private void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();
        Book book = new Book(id, title, author);
        library.addBook(book);
    }
    private void borrowBook() {
        System.out.print("Enter Book ID to borrow: ");
        int id = sc.nextInt();
        library.borrowBook(id);
    }
    private void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();
        library.returnBook(id);
    }
}
