class PrintedBook extends Book {
    private int pages;

    public PrintedBook(String isbn, String title, String author, int pages) {
        super(isbn, title, author);
        this.pages = pages;
    }

    public void displayInfo() {
        System.out.println("[Printed Book] " + title + " | Author: " + author + " | ISBN: " + isbn + " | Pages: " + pages);
    }
}
