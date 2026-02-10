package LMSystem1;

public class Member extends User {
    private int borrowedBooksCount;
    private static final int MAX_BORROW_LIMIT = 5;

    //constructors
    public Member(){
        super();
        this.borrowedBooksCount = 0;
    }

    public Member(String name, String contactInfo){
        super(name, contactInfo);
        this.borrowedBooksCount = 0;
    }

    @Override
    public boolean canBorrowBooks() {
        return borrowedBooksCount < MAX_BORROW_LIMIT;
    }

    @Override
    public void displayDashboard(){
        System.out.println("Member Dashboard:");
        System.out.println("Borrowed Books Count: " + borrowedBooksCount);
    }

}
