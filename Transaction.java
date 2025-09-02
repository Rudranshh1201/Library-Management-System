import java.util.Date;

class Transaction {
    Book book;
    Member member;
    Date borrowDate, returnDate;
    double lateFee = 0;

    public Transaction(Book book, Member member, Date borrowDate) {
        this.book = book;
        this.member = member;
        this.borrowDate = borrowDate;
    }

    public void returnBook(Date returnDate) throws LateReturnException {
        this.returnDate = returnDate;
        long diff = returnDate.getTime() - borrowDate.getTime();
        long days = diff / (1000 * 60 * 60 * 24);

        if (days > 7) {
            lateFee = (days - 7) * 10;
            throw new LateReturnException("Late Return! Fine: Rs. " + lateFee);
        }
    }

    public void printTransaction() {
        System.out.println("Txn -> " + member.getName() + " | Book: " + book.getTitle() +
                " | Borrowed: " + borrowDate + (returnDate != null ? " | Returned: " + returnDate + " | Fine: Rs." + lateFee : " | Not Returned"));
    }
}
