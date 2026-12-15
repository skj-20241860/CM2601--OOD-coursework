package model;

public class RescueIncident {

    private String incidentID;
    private Animal animal;
    private String condition;
    private String location;
    private boolean immediateDanger;
    private String specialRequirements;
    private String reporterContact;
    private String priority;
    private String status;
    private String assignedTeamID;

    // Constructor
    public RescueIncident(String incidentID, Animal animal, String condition,
                          String location, boolean immediateDanger,
                          String specialRequirements, String reporterContact) {

        this.incidentID = incidentID;
        this.animal = animal;
        this.condition = condition;
        this.location = location;
        this.immediateDanger = immediateDanger;
        this.specialRequirements = specialRequirements;
        this.reporterContact = reporterContact;
        this.priority = "Not Assessed";
        this.status = "Pending Assignment";
        this.assignedTeamID = "";
    }

    // Getters
    public String getIncidentID() {
        return incidentID;
    }

    public Animal getAnimal() {
        return animal;
    }

    public String getCondition() {
        return condition;
    }

    public String getLocation() {
        return location;
    }

    public boolean isImmediateDanger() {
        return immediateDanger;
    }

    public String getSpecialRequirements() {
        return specialRequirements;
    }

    public String getReporterContact() {
        return reporterContact;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Display incident information
    public void displayIncidentDetails() {

        System.out.println("\n----- RESCUE INCIDENT -----");

        System.out.println("Incident ID: " + incidentID);

        animal.displayAnimalDetails();

        System.out.println("Condition: " + condition);
        System.out.println("Location: " + location);
        System.out.println("Immediate Danger: " + immediateDanger);
        System.out.println("Special Requirements: " + specialRequirements);
        System.out.println("Reporter Contact: " + reporterContact);
        System.out.println("Priority: " + priority);
        System.out.println("Status: " + status);
    }
    public String getAssignedTeamID() {
        return assignedTeamID;
    }

    public void setAssignedTeamID(String assignedTeamID) {
        this.assignedTeamID = assignedTeamID;
    }
}