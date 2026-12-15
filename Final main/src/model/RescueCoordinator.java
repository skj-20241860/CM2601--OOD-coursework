package model;

public class RescueCoordinator {

    private String coordinatorID;
    private String coordinatorName;
    private String contactNumber;

    // Constructor
    public RescueCoordinator(String coordinatorID, String coordinatorName,
                             String contactNumber) {

        this.coordinatorID = coordinatorID;
        this.coordinatorName = coordinatorName;
        this.contactNumber = contactNumber;
    }

    // Getters
    public String getCoordinatorID() {
        return coordinatorID;
    }

    public String getCoordinatorName() {
        return coordinatorName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    // Setters
    public void setCoordinatorName(String coordinatorName) {
        this.coordinatorName = coordinatorName;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    // Display coordinator information
    public void displayCoordinatorDetails() {

        System.out.println("\n----- COORDINATOR DETAILS -----");
        System.out.println("Coordinator ID: " + coordinatorID);
        System.out.println("Name: " + coordinatorName);
        System.out.println("Contact Number: " + contactNumber);
    }
}