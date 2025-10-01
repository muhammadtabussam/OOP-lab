import java.util.Scanner;
abstract class LibraryAccount {
    protected String memberName;
    protected int booksBorrowed;
    protected int lateReturns;
    protected int penaltyPerBook;
    protected int membershipFee;
    public LibraryAccount(String memberName, int membershipFee, int penaltyPerBook) {
        this.memberName = memberName;
        this.membershipFee = membershipFee;
        this.penaltyPerBook = penaltyPerBook;
        this.booksBorrowed = 0;
        this.lateReturns = 0;
    }
    public void borrowBook() {
        booksBorrowed++;
    }
    public void returnLateBook() {
        lateReturns++;
    }
    public abstract int calculatePenalty();
    public abstract void monthlyProcess();
}
class StudentAccount extends LibraryAccount {
    private static final int MAX_BORROW = 5;
    public StudentAccount(String memberName, int membershipFee, int penaltyPerBook) {
        super(memberName, membershipFee, penaltyPerBook);
    }
    public void borrowBook() {
        if (booksBorrowed < MAX_BORROW) {
            super.borrowBook();
        } else {
            System.out.println("Warning: Student borrow limit reached (5 books).");
        }
    }
    public int calculatePenalty() {
        return lateReturns * penaltyPerBook;
    }


    public void monthlyProcess() {
        int penalty = calculatePenalty();
        int total = penalty + membershipFee;
        System.out.println("\nMonthly Summary:");
        System.out.println("Member: " + memberName);
        System.out.println("Type: Student");
        System.out.println("Books Borrowed: " + booksBorrowed);
        System.out.println("Late Returns: " + lateReturns);
        System.out.println("Penalty: Rs. " + penalty);
        System.out.println("Membership Fee: Rs. " + membershipFee);
        System.out.println("Total Amount Due: Rs. " + total);
    }
}

class FacultyAccount extends LibraryAccount {
    public FacultyAccount(String memberName, int membershipFee, int penaltyPerBook) {
        super(memberName, membershipFee, penaltyPerBook);
    }
    public int calculatePenalty() {
        int chargeableLate = Math.max(0, lateReturns - 2);
        return chargeableLate * penaltyPerBook;
    }
    public void monthlyProcess() {
        int penalty = calculatePenalty();
        int total = penalty + membershipFee;
        System.out.println("\nMonthly Summary:");
        System.out.println("Member: " + memberName);
        System.out.println("Type: Faculty");
        System.out.println("Books Borrowed: " + booksBorrowed);
        System.out.println("Late Returns: " + lateReturns);
        System.out.println("Penalty: Rs. " + penalty);
        System.out.println("Membership Fee: Rs. " + membershipFee);
        System.out.println("Total Amount Due: Rs. " + total);
    }
}


public class LibraryTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to ABC Library System\n");
        System.out.print("Enter member name: ");
        String name = sc.nextLine();
        System.out.print("Enter account type (student/faculty): ");
        String type = sc.nextLine().trim().toLowerCase();

        LibraryAccount account;
        int membershipFee, penaltyPerBook;
        if (type.equals("student")) {
            membershipFee = 200;
            penaltyPerBook = 100;
            account = new StudentAccount(name, membershipFee, penaltyPerBook);
        } else if (type.equals("faculty")) {
            membershipFee = 500;
            penaltyPerBook = 50;
            account = new FacultyAccount(name, membershipFee, penaltyPerBook);
        } else {
            System.out.println("Invalid account type.");
            sc.close();
            return;
        }

        // Simulate borrowing and late returns
        System.out.print("\nHow many books to borrow? ");
        int borrow = sc.nextInt();
        for (int i = 0; i < borrow; i++) {
            account.borrowBook();
        }
        System.out.print("How many books returned late? ");
        int late = sc.nextInt();
        for (int i = 0; i < late; i++) {
            account.returnLateBook();
        }

        account.monthlyProcess();
        sc.close();
    }
}

