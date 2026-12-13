import java.io.Serializable;

public class Complaint implements Serializable {
    private static final long serialVersionUID = 1L;

    private int complaintId;
    private String citizenName;
    private String mobileNumber;
    private String category;
    private String description;
    private String status;
    private String remarks;

    public Complaint(int complaintId, String citizenName, String mobileNumber,
                     String category, String description) {
        this.complaintId = complaintId;
        this.citizenName = citizenName;
        this.mobileNumber = mobileNumber;
        this.category = category;
        this.description = description;
        this.status = "Registered";
        this.remarks = "No remarks yet.";
    }

    public int getComplaintId() {
        return complaintId;
    }

    public String getCitizenName() {
        return citizenName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void updateStatus(String status, String remarks) {
        this.status = status;
        this.remarks = remarks;
    }

    public void displayComplaint() {
        System.out.println("----------------------------------------");
        System.out.println("Complaint ID : " + complaintId);
        System.out.println("Citizen Name : " + citizenName);
        System.out.println("Mobile       : " + mobileNumber);
        System.out.println("Category     : " + category);
        System.out.println("Description  : " + description);
        System.out.println("Status       : " + status);
        System.out.println("Remarks      : " + remarks);
        System.out.println("----------------------------------------");
    }
}
