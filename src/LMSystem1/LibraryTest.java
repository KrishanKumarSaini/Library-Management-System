package LMSystem1;

public class LibraryTest {

    public static void main(String[] args) {

        User m1 = new Member("Aman", "9999999999");
        User l1 = new Librarian("Rohit", "8888888888", "EMP-101");

        m1.displayDashboard();
        l1.displayDashboard();

        System.out.println("Total Users: " + User.getTotalUsers());

        Book tb = new TextBook("111", 3, "Author A", "CS", "Java");
        Book nb = new NovelBook("222", "Harry Potter", "JK Rowling", "Fantasy");

        tb.displayBookDetails();
        nb.displayBookDetails();

        System.out.println("Available: " + tb.isAvailable());

        boolean success = tb.lend(m1);

        System.out.println("Lent: " + success);
        System.out.println("Available after lend: " + tb.isAvailable());

        tb.returnBook(m1);

        System.out.println("Available after return: " + tb.isAvailable());
    }
}

