import java.io.*;
import java.util.ArrayList;

public class ComplaintManager {
    private ArrayList<Complaint> complaints;
    private final String fileName = "complaints.dat";
    private int nextComplaintId = 1001;

    public ComplaintManager() {
        complaints = new ArrayList<>();
        loadFromFile();
        updateNextComplaintId();
    }

    public void registerComplaint(String name, String mobile, String category,
                                  String description) {
        Complaint complaint = new Complaint(nextComplaintId++, name, mobile,
                                            category, description);
        complaints.add(complaint);
        saveToFile();

        System.out.println("\nComplaint registered successfully!");
        System.out.println("Your Complaint ID is: " + complaint.getComplaintId());
        System.out.println("Current Status: " + complaint.getStatus());
    }

    public Complaint searchComplaint(int complaintId) {
        for (Complaint complaint : complaints) {
            if (complaint.getComplaintId() == complaintId) {
                return complaint;
            }
        }
        return null;
    }

    public void trackComplaint(int complaintId) {
        Complaint complaint = searchComplaint(complaintId);

        if (complaint != null) {
            complaint.displayComplaint();
        } else {
            System.out.println("Complaint not found. Please check the ID.");
        }
    }

    public void viewComplaintsByMobile(String mobile) {
        boolean found = false;

        for (Complaint complaint : complaints) {
            if (complaint.getMobileNumber().equals(mobile)) {
                complaint.displayComplaint();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No complaints found for this mobile number.");
        }
    }

    public void viewAllComplaints() {
        if (complaints.isEmpty()) {
            System.out.println("No complaints have been registered.");
            return;
        }

        for (Complaint complaint : complaints) {
            complaint.displayComplaint();
        }
    }

    public void updateComplaintStatus(int complaintId, String newStatus,
                                      String remarks) {
        Complaint complaint = searchComplaint(complaintId);

        if (complaint == null) {
            System.out.println("Complaint not found.");
            return;
        }

        complaint.updateStatus(newStatus, remarks);
        saveToFile();
        System.out.println("Complaint status updated successfully.");
    }

    private void updateNextComplaintId() {
        for (Complaint complaint : complaints) {
            if (complaint.getComplaintId() >= nextComplaintId) {
                nextComplaintId = complaint.getComplaintId() + 1;
            }
        }
    }

    public void saveToFile() {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(fileName))) {
            output.writeObject(complaints);
        } catch (IOException e) {
            System.out.println("Error saving complaint records: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(fileName);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(fileName))) {
            complaints = (ArrayList<Complaint>) input.readObject();
            System.out.println("Previous complaint records loaded successfully.");
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            System.out.println("Could not load saved records: " + e.getMessage());
            complaints = new ArrayList<>();
        }
    }
}
