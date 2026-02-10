package LMSystem1;

public abstract class User {
    private final String userId;
    private String name;
    private String contactInfo;
    private static int totalUsers = 0;
    private static int idCounter = 0;

    //getters
    public String getName(){
        return name;
    }
    public String getContactInfo(){
        return contactInfo;
    }

    //setters
    public void setName(String name){
        this.name = name;
    }
    public void setContactInfo(String contactInfo){
        this.contactInfo = contactInfo;
    }

    public String getUserId(){
        return  userId;
    }

    public static int getTotalUsers(){
        return totalUsers;
    }

    //default constructor
    public final static String generateUniqueId() {
        return String.valueOf(++idCounter);
    }

    public User(){
        this.userId = generateUniqueId();
        totalUsers++;
    }

    //parameterized constructor
    public User(String name, String contactInfo){
        this.userId = generateUniqueId();
        this.name = name;
        this.contactInfo = contactInfo;
        totalUsers++;
    }

    //copy constructor
    public User(User u){
        this.userId = u.userId;
        this.name = u.name;
        this.contactInfo = u.contactInfo;
        totalUsers++;
    }

    //abstract methods
    public abstract void displayDashboard();
    public abstract boolean canBorrowBooks();
}
