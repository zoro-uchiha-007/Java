import java.util.ArrayList;
import java.util.List;

class Book {
    String title, author;
    int loanDays;

    Book(String title) {
        this(title, "Unknown");
    }

    Book(String title, String author) {
        this(title, author, 14);
    }

    Book(String title, String author, int loanDays) {
        this.title = title;
        this.author = author;
        this.loanDays = loanDays;
    }
}

class Member {
    String name;
    List<String> borrowed = new ArrayList<>();

    Member(String name) {
        this.name = name;
    }

    void borrow(Book b) {
        System.out.println("borrow(Book)");
        borrow(b, b.loanDays);
    }

    void borrow(Book b, int days) {
        System.out.println("borrow(Book, int): " + b.title + " for " + days + " days");
        borrowed.add(b.title);
    }

    void borrow(Book... books) {
        System.out.println("borrow(Book...): " + books.length + " books");
        for (Book b : books) {
            borrow(b);
        }
    }

    long calculateFine(int days) {
        System.out.println("calculateFine(int)");
        return days > 0 ? days * 500L : 0L;
    }

    long calculateFine(long milliseconds) {
        System.out.println("calculateFine(long)");
        return calculateFine((int) (milliseconds / 86400000L));
    }

    long calculateFine(int days, boolean isPremiumMember) {
        System.out.println("calculateFine(int, boolean)");
        long fine = calculateFine(days);
        return isPremiumMember ? fine / 2 : fine;
    }

    static String format(long paise) {
        return String.format("Rs. %d.%02d", paise / 100, paise % 100);
    }
}

public class Q16 {
    public static void main(String[] args) {
        Book b1 = new Book("Java Basics");
        Book b2 = new Book("Data Structures", "Knuth");
        Book b3 = new Book("Algorithms", "Cormen", 21);

        Member m = new Member("Asha");
        m.borrow(b1);
        m.borrow(b2, 7);
        m.borrow(b1, b2, b3);
        System.out.println("Borrowed: " + m.borrowed);

        System.out.println(Member.format(m.calculateFine(3)));
        System.out.println(Member.format(m.calculateFine(3L * 86400000L)));
        System.out.println(Member.format(m.calculateFine((short) 4)));
        System.out.println(Member.format(m.calculateFine(5, true)));
        System.out.println(Member.format(m.calculateFine(5, false)));
    }
}
