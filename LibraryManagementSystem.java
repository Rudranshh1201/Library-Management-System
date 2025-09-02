import java.time.LocalDate;
import java.util.*;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Search Book");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Show Transactions");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // flush newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Book Type (1. EBook 2. PrintedBook): ");
                    int type = sc.nextInt();
                    if (type == 1) {
                        System.out.print("Enter File Size (MB): ");
                        double size = sc.nextDouble();
                        library.addBook(new EBook(isbn, title, author, size));
                    } else {
                        System.out.print("Enter Page Count: ");
                        int pages = sc.nextInt();
                        library.addBook(new PrintedBook(isbn, title, author, pages));
                    }
                    break;

                case 2:
                    System.out.print("Enter Member ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Member Type (1. Student 2. Teacher): ");
                    int mtype = sc.nextInt();
                    if (mtype == 1) library.addMember(new Student(id, name));
                    else library.addMember(new Teacher(id, name));
                    break;

                case 3:
                    System.out.print("Enter keyword (title/author/isbn): ");
                    String key = sc.nextLine();
                    library.searchBook(key);
                    break;

                case 4:
                    System.out.print("Enter ISBN to borrow: ");
                    String bisbn = sc.nextLine();
                    System.out.print("Enter Member ID: ");
                    int mid = sc.nextInt();
                    try {
                        library.borrowBook(bisbn, mid);
                    } catch (BookNotAvailableException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    System.out.print("Enter ISBN to return: ");
                    String risbn = sc.nextLine();
                    System.out.print("Enter Member ID: ");
                    int rid = sc.nextInt();
                    library.returnBook(risbn, rid);
                    break;

                case 6:
                    library.showTransactions();
                    break;

                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}