package model;

public class Equipment {

    private String equipmentID;
    private String equipmentName;
    private String description;
    private boolean available;

    // Constructor
    public Equipment(String equipmentID, String equipmentName,
                     String description, boolean available) {

        this.equipmentID = equipmentID;
        this.equipmentName = equipmentName;
        this.description = description;
        this.available = available;
    }

    // Getters
    public String getEquipmentID() {
        return equipmentID;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public String getDescription() {
        return description;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setters
    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Display equipment information
    public void displayEquipmentDetails() {

        System.out.println("\n----- EQUIPMENT DETAILS -----");
        System.out.println("Equipment ID: " + equipmentID);
        System.out.println("Equipment Name: " + equipmentName);
        System.out.println("Description: " + description);
        System.out.println("Available: " + available);
    }
}