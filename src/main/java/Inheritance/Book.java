
package Inheritance;

public class Book {

    private int id;
    private String title, author;
    private boolean available = true;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    void BookIssued() {
        if (available) {
            available = false;
            System.out.println("Issued");
        } else {
            System.out.println("Already issued");
        }
    }

    void display() {
        System.out.println(id + " " + title + " by " + author
                + " Available: " + available);
    }

    public static void main(String[] args) {

        Book b = new Book(1001, "xyz", "author");

        b.display();

        b.BookIssued();

        b.display();
    }
}
