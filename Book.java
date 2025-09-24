package library;
public class Book {
    private int id;
    private String title;
    private String author;
    private boolean available;
    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public boolean isAvailable() {
        return available;
    }
    public void borrowBook() {
        available = false;
    }
    public void returnBook() {
        available = true;
    }
    public void displayBook() {
        System.out.printf("ID: %d | %s by %s | %s%n",
                id, title, author, (available ? "Available" : "Not Available"));
    }
}
