public class Citizen extends User {
    private static final long serialVersionUID = 1L;

    public Citizen(String name, String mobileNumber) {
        super(name, mobileNumber);
    }

    @Override
    public void displayRole() {
        System.out.println("Logged in as Citizen");
    }
}
