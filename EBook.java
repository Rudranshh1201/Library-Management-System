import java.util.Scanner;

class EBook extends Book {
    private double fileSizeMB;

    public EBook(String isbn, String title, String author, double fileSizeMB) {
        super(isbn, title, author);
        this.fileSizeMB = fileSizeMB;
    }

    public void displayInfo() {
        System.out.println("[E-Book] " + title + " | Author: " + author + " | ISBN: " + isbn + " | File Size: " + fileSizeMB + "MB");
    }
}
