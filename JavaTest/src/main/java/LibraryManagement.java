
import java.util.ArrayList;
import java.util.List;
abstract class LibraryItem {
    private int id;
    private String title;
    private boolean available = true;
    public LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
    }
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public boolean isAvailable() {
        return available;
    }
    public abstract int getLoanDays();
    public abstract double calculateFine(int daysLate);
    public void checkOut() {
        if (!available) {
            throw new IllegalStateException("Item already checked out.");
        }
        available = false;
    }
    public void checkIn() {
        if (available) {
            throw new IllegalStateException("Item already available.");
        }
        available = true;
    }
}
class Book extends LibraryItem {
    public Book(int id, String title) {
        super(id, title);
    }
    public int getLoanDays() {
        return 14;
    }
    public double calculateFine(int daysLate) {
        return daysLate * 2.0;
    }
}
class Magazine extends LibraryItem {
    public Magazine(int id, String title) {
        super(id, title);
    }
    public int getLoanDays() {
        return 7;
    }
    public double calculateFine(int daysLate) {
        return daysLate * 1.0;
    }
}
class DVD extends LibraryItem {
    public DVD(int id, String title) {
        super(id, title);
    }
    public int getLoanDays() {
        return 3;
    }
    public double calculateFine(int daysLate) {
        return daysLate * 5.0;
    }
}
class LimitExceededException extends Exception {
    public LimitExceededException(String message) {
        super(message);
    }
}
class Member {
    private List<LibraryItem> borrowedItems = new ArrayList<>();
    public void borrowItem(LibraryItem item) throws LimitExceededException {
        if (borrowedItems.size() >= 3) {
            throw new LimitExceededException("Cannot borrow more than 3 items.");
        }
        item.checkOut();
        borrowedItems.add(item);
        System.out.println(item.getTitle() + " borrowed successfully.");
    }
    public double returnItem(LibraryItem item, int daysLate) {
        if (borrowedItems.contains(item)) {
            borrowedItems.remove(item);
            item.checkIn();
            return item.calculateFine(daysLate);
        }
        return 0;
    }
}
public class LibraryManagement {
    public static void main(String[] args) {
        LibraryItem book = new Book(101, "Java Programming");
        LibraryItem magazine = new Magazine(102, "It Ends With Us");
        LibraryItem dvd = new DVD(103, "Morasaki Bookstore");
        List<LibraryItem> items = new ArrayList<>();
        items.add(book);
        items.add(magazine);
        items.add(dvd);
        System.out.println("LIBRARY ITEMS");
        for(LibraryItem item : items) {
            System.out.println("ID: " + item.getId());
            System.out.println("Title: " + item.getTitle());
            System.out.println("Loan Days: " + item.getLoanDays());
            System.out.println("Available: " + item.isAvailable());
            System.out.println("Fine for 2 days late: Rs. " + item.calculateFine(5));
            System.out.println();
        }
        System.out.println("MEMBER BORROWING");
        Member member = new Member();
        try{
            member.borrowItem(book);
            member.borrowItem(magazine);
            member.borrowItem(dvd);
            System.out.println("\nMEMBER RETURNING");
            double fine = member.returnItem(book, 2);
            System.out.println("Fine: Rs. " + fine);
        }catch (LimitExceededException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("\nCHECKOUT STATUS");
        System.out.println("Book Available: " + book.isAvailable());
    }
}
