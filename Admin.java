public class Admin extends User {
    private static final long serialVersionUID = 1L;

    public Admin() {
        super("Administrator", "0000000000");
    }

    @Override
    public void displayRole() {
        System.out.println("Logged in as Administrator");
    }
}
