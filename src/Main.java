import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        TransactionService transactionService = new TransactionService(library);

        while (true) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Book");
            System.out.println("2. Add Student Member");
            System.out.println("3. Add Faculty Member");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Display All Books");
            System.out.println("7. Display All Members (Basic)");
            System.out.println("8. View Member Status (Detailed)");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Book ID: ");
                    String bid = sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author Name: ");
                    String authorName = sc.nextLine();
                    Book book = new Book(bid, title, new Author(authorName));
                    library.addBook(book);
                    break;

                case 2:
                    System.out.print("Student ID: ");
                    String sid = sc.nextLine();
                    System.out.print("Student Name: ");
                    String sname = sc.nextLine();
                    library.addMember(new StudentMember(sid, sname));
                    break;

                case 3:
                    System.out.print("Faculty ID: ");
                    String fid = sc.nextLine();
                    System.out.print("Faculty Name: ");
                    String fname = sc.nextLine();
                    library.addMember(new FacultyMember(fid, fname));
                    break;

                case 4:
                    System.out.print("Book ID: ");
                    String ibid = sc.nextLine();
                    System.out.print("Member ID: ");
                    String imid = sc.nextLine();
                    transactionService.issueBook(ibid, imid);
                    break;

                case 5:
                    System.out.print("Book ID: ");
                    String rbid = sc.nextLine();
                    System.out.print("Member ID: ");
                    String rmid = sc.nextLine();
                    System.out.print("Days late: ");
                    int days = sc.nextInt();
                    sc.nextLine();
                    transactionService.returnBook(rbid, rmid, days);
                    break;

                case 6:
                    System.out.println("\n--- All Books ---");
                    for (Book b : library.getBooks()) {
                        System.out.println(b);
                    }
                    System.out.println("------------------------");
                    break;

                case 7:
                    System.out.println("\n--- All Members (Basic) ---");
                    for (Member m : library.getMembers()) {
                        System.out.println(m);
                    }
                    System.out.println("------------------------");
                    break;

                case 8:
                    System.out.print("Enter Member ID: ");
                    String mid = sc.nextLine();
                    Member member = library.findMemberById(mid);
                    if (member == null) {
                        System.out.println("Sorry, Member not found!");
                        break;
                    }
                    System.out.println("\n=== MEMBER STATUS ===");
                    System.out.println(member);
                    System.out.println("Type: " + (member instanceof StudentMember ? "Student" : "Faculty"));

                    List<Book> borrowed = member.getBorrowedBooks();
                    if (borrowed.isEmpty()) {
                        System.out.println("No books currently borrowed.");
                    } else {
                        System.out.println("Borrowed Books:");
                        for (Book b : borrowed) {
                            System.out.println("   -> " + b.getTitle() + " (" + b.getBookId() + ")");
                        }
                    }
                    break;

                case 9:
                    System.out.println("Thank you! Have a great day");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}