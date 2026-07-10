import java.util.ArrayList;
import java.util.List;

abstract class Member {
    private String memberId;
    private String name;
    private List<Book> borrowedBooks;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public List<Book> getBorrowedBooks() { return borrowedBooks; }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    public abstract double calculateFine(int daysLate);

    public String toString() {
        return "Member[" + memberId + "]: " + name + " | Borrowed Books: " + borrowedBooks.size();
    }
}