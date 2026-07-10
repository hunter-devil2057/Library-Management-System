import java.util.ArrayList;
import java.util.List;

class Library {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    public boolean addBook(Book book) {
        if (findBookById(book.getBookId()) != null) {
            System.out.println("Sorry, Book with this ID already exists!");
            return false;
        }
        books.add(book);
        System.out.println("Book added successfully!");
        return true;
    }

    public boolean addMember(Member member) {
        if (findMemberById(member.getMemberId()) != null) {
            System.out.println("Sorry, Member with this ID already exists!");
            return false;
        }
        members.add(member);
        System.out.println("Member added successfully!");
        return true;
    }

    public Book findBookById(String bookId) {
        for (Book b : books) {
            if (b.getBookId().equals(bookId)) return b;
        }
        return null;
    }

    public Member findMemberById(String memberId) {
        for (Member m : members) {
            if (m.getMemberId().equals(memberId)) return m;
        }
        return null;
    }

    public List<Book> getBooks() { return books; }
    public List<Member> getMembers() { return members; }
}