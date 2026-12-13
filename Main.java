import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final ComplaintManager manager = new ComplaintManager();

    // Demonstration credentials only. Change these before your presentation.
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n==========================================");
            System.out.println(" PUBLIC COMPLAINT REGISTRATION AND");
            System.out.println(" RESOLUTION SYSTEM");
            System.out.println("==========================================");
            System.out.println("1. Citizen");
            System.out.println("2. Administrator");
            System.out.println("3. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    citizenMenu();
                    break;
                case 2:
                    if (adminLogin()) {
                        adminMenu();
                    }
                    break;
                case 3:
                    manager.saveToFile();
                    System.out.println("Thank you for using the system.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);

        sc.close();
    }

    private static void citizenMenu() {
        Citizen citizen = new Citizen("Citizen", "Not provided");
        citizen.displayRole();

        int choice;
        do {
            System.out.println("\n----------- CITIZEN MENU -----------");
            System.out.println("1. Register Complaint");
            System.out.println("2. Track Complaint");
            System.out.println("3. View My Complaints");
            System.out.println("4. Back to Main Menu");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    registerComplaint();
                    break;
                case 2:
                    int id = readInt("Enter Complaint ID: ");
                    manager.trackComplaint(id);
                    break;
                case 3:
                    String mobile = readMobile();
                    manager.viewComplaintsByMobile(mobile);
                    break;
                case 4:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }

    private static void registerComplaint() {
        System.out.println("\n------ COMPLAINT REGISTRATION ------");

        String name = readNonEmpty("Enter Citizen Name: ");
        String mobile = readMobile();

        System.out.println("\nSelect Complaint Category:");
        System.out.println("1. Water Supply");
        System.out.println("2. Electricity");
        System.out.println("3. Road and Transportation");
        System.out.println("4. Sanitation and Waste Management");
        System.out.println("5. Street Lights");
        System.out.println("6. Public Safety");
        System.out.println("7. Other");

        int categoryChoice = readInt("Enter category choice: ");
        String category;

        switch (categoryChoice) {
            case 1: category = "Water Supply"; break;
            case 2: category = "Electricity"; break;
            case 3: category = "Road and Transportation"; break;
            case 4: category = "Sanitation and Waste Management"; break;
            case 5: category = "Street Lights"; break;
            case 6: category = "Public Safety"; break;
            case 7: category = "Other"; break;
            default:
                System.out.println("Invalid category. Complaint not registered.");
                return;
        }

        String description = readNonEmpty("Enter Complaint Description: ");
        manager.registerComplaint(name, mobile, category, description);
    }

    private static boolean adminLogin() {
        System.out.println("\n---------- ADMIN LOGIN ----------");
        String username = readNonEmpty("Username: ");
        String password = readNonEmpty("Password: ");

        if (username.equals(ADMIN_USERNAME) &&
            password.equals(ADMIN_PASSWORD)) {
            Admin admin = new Admin();
            admin.displayRole();
            System.out.println("Login successful.");
            return true;
        }

        System.out.println("Invalid username or password. Access denied.");
        return false;
    }

    private static void adminMenu() {
        int choice;

        do {
            System.out.println("\n----------- ADMIN MENU -----------");
            System.out.println("1. View All Complaints");
            System.out.println("2. Search Complaint");
            System.out.println("3. Update Complaint Status");
            System.out.println("4. Logout");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    manager.viewAllComplaints();
                    break;
                case 2:
                    int id = readInt("Enter Complaint ID: ");
                    manager.trackComplaint(id);
                    break;
                case 3:
                    updateComplaint();
                    break;
                case 4:
                    System.out.println("Administrator logged out.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }

    private static void updateComplaint() {
        int id = readInt("Enter Complaint ID: ");

        System.out.println("\nSelect New Status:");
        System.out.println("1. Registered");
        System.out.println("2. In Progress");
        System.out.println("3. Resolved");

        int statusChoice = readInt("Enter status choice: ");
        String status;

        switch (statusChoice) {
            case 1: status = "Registered"; break;
            case 2: status = "In Progress"; break;
            case 3: status = "Resolved"; break;
            default:
                System.out.println("Invalid status.");
                return;
        }

        String remarks = readNonEmpty("Enter resolution/action remarks: ");
        manager.updateComplaintStatus(id, status, remarks);
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readNonEmpty(String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    private static String readMobile() {
        while (true) {
            System.out.print("Enter 10-digit Mobile Number: ");
            String mobile = sc.nextLine().trim();

            if (mobile.matches("[0-9]{10}")) {
                return mobile;
            }
            System.out.println("Invalid mobile number. Enter exactly 10 digits.");
        }
    }
}
