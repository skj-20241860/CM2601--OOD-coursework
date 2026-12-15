package model;

import java.util.ArrayList;
import java.util.List;

public class RescueTeam {

    private String teamID;
    private List<String> teamMembers;
    private List<String> animalCategories;
    private List<String> rescueSkills;
    private List<String> availableEquipment;
    private String status;
    private int maximumIncidents;
    private int currentIncidents;

    // Constructor
    public RescueTeam(String teamID, List<String> teamMembers,
                      List<String> animalCategories, List<String> rescueSkills,
                      List<String> availableEquipment, int maximumIncidents) {

        this.teamID = teamID;
        this.teamMembers = new ArrayList<>(teamMembers);
        this.animalCategories = new ArrayList<>(animalCategories);
        this.rescueSkills = new ArrayList<>(rescueSkills);
        this.availableEquipment = new ArrayList<>(availableEquipment);
        this.status = "Available";
        this.maximumIncidents = maximumIncidents;
        this.currentIncidents = 0;
    }

    // Getters
    public String getTeamID() {
        return teamID;
    }

    public List<String> getTeamMembers() {
        return new ArrayList<>(teamMembers);
    }

    public List<String> getAnimalCategories() {
        return new ArrayList<>(animalCategories);
    }

    public List<String> getRescueSkills() {
        return new ArrayList<>(rescueSkills);
    }

    public List<String> getAvailableEquipment() {
        return new ArrayList<>(availableEquipment);
    }

    public String getStatus() {
        return status;
    }

    public int getMaximumIncidents() {
        return maximumIncidents;
    }

    public int getCurrentIncidents() {
        return currentIncidents;
    }

    // Setters
    public void setStatus(String status) {
        this.status = status;
    }

    // Check team availability
    public boolean isAvailable() {
        return status.equalsIgnoreCase("Available")
                && currentIncidents < maximumIncidents;
    }

    // Assign an incident to the team
    public void assignIncident() {

        if (isAvailable()) {
            currentIncidents++;

            if (currentIncidents >= maximumIncidents) {
                status = "Assigned";
            }
        }
    }

    // Complete an incident
    public void completeIncident() {

        if (currentIncidents > 0) {
            currentIncidents--;
        }

        if (currentIncidents < maximumIncidents
                && !status.equalsIgnoreCase("Unavailable")) {
            status = "Available";
        }
    }

    // Display team information
    public void displayTeamDetails() {

        System.out.println("\n----- RESCUE TEAM -----");
        System.out.println("Team ID: " + teamID);
        System.out.println("Members: " + teamMembers);
        System.out.println("Animal Categories: " + animalCategories);
        System.out.println("Rescue Skills: " + rescueSkills);
        System.out.println("Equipment: " + availableEquipment);
        System.out.println("Status: " + status);
        System.out.println("Maximum Incidents: " + maximumIncidents);
        System.out.println("Current Incidents: " + currentIncidents);
    }
}