class TransactionService {
    private Library library;

    public TransactionService(Library library) {
        this.library = library;
    }

    public void issueBook(String bookId, String memberId) {
        Book book = library.findBookById(bookId);
        Member member = library.findMemberById(memberId);

        if (book == null) {
            System.out.println("Book with ID '" + bookId + "' does not exist!");
            return;
        }
        if (member == null) {
            System.out.println("Member with ID '" + memberId + "' does not exist!");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("Book is already issued to someone else!");
            return;
        }

        book.setAvailable(false);
        member.borrowBook(book);
        System.out.println("Book issued successfully to " + member.getName());
    }

    public void returnBook(String bookId, String memberId, int daysLate) {
        Book book = library.findBookById(bookId);
        Member member = library.findMemberById(memberId);

        if (book == null) {
            System.out.println("Book with ID '" + bookId + "' does not exist!");
            return;
        }
        if (member == null) {
            System.out.println("Member with ID '" + memberId + "' does not exist!");
            return;
        }
        if (book.isAvailable()) {
            System.out.println("This book was not issued!");
            return;
        }

        book.setAvailable(true);
        member.returnBook(book);

        double fine = member.calculateFine(daysLate);
        System.out.println("Book returned successfully!");

        if (fine > 0) {
            System.out.println("Fine for " + daysLate + " days late: Rs. " + fine);
        } else {
            System.out.println("No fine.");
        }
    }
}