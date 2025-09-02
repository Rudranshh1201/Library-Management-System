import java.time.LocalDate;
import java.util.*;

class Library {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<Transaction> transactions = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public void searchBook(String keyword) {
        for (Book b : books) {
            if (b.getTitle().contains(keyword) || b.getAuthor().contains(keyword) || b.getIsbn().equals(keyword)) {
                b.displayInfo();
            }
        }
    }

    public void borrowBook(String isbn, int memberId) throws BookNotAvailableException {
        Book book = books.stream().filter(b -> b.getIsbn().equals(isbn)).findFirst().orElse(null);
        Member member = members.stream().filter(m -> m.getMemberId() == memberId).findFirst().orElse(null);

        if (book == null || member == null) {
            System.out.println("Book/Member not found!");
            return;
        }
        if (!book.isAvailable()) throw new BookNotAvailableException("Book already borrowed!");

        book.setAvailable(false);
        Transaction txn = new Transaction(book, member, new Date());
        transactions.add(txn);
        System.out.println(member.getName() + " borrowed " + book.getTitle());
    }

    public void returnBook(String isbn, int memberId) {
        for (Transaction t : transactions) {
            if (t.book.getIsbn().equals(isbn) && t.member.getMemberId() == memberId && t.returnDate == null) {
                try {
                    t.returnBook(new Date());
                    t.book.setAvailable(true);
                } catch (LateReturnException e) {
                    System.out.println(e.getMessage());
                }
                return;
            }
        }
        System.out.println("Transaction not found!");
    }

    public void showTransactions() {
        for (Transaction t : transactions) {
            t.printTransaction();
        }
    }
}
