package LMSystem1;

public class Librarian extends User{
    private String employeeNumber;

    //constructors
    public Librarian(String name, String contactInfo, String employeeNumber) {
        super(name, contactInfo);
        this.employeeNumber = employeeNumber;
    }

    @Override
    public void displayDashboard() {
        System.out.println("Librarian Dashboard employee number: " + employeeNumber);
    }

    @Override
    public boolean canBorrowBooks() {
        return true; // Librarians cannot borrow books
    }

    public void addNewBook(Book book){
        //logic later
    }

    public void removeBook(Book book){
        //logic later
    }
}
