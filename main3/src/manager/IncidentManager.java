package manager;

import model.Animal;
import model.RescueIncident;
import model.RescueTeam;
import service.PriorityCalculator;
import service.TeamMatcher;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class IncidentManager {

    private List<RescueIncident> incidents;
    private List<RescueTeam> rescueTeams;

    private PriorityCalculator priorityCalculator;
    private TeamMatcher teamMatcher;

    // Constructor
    public IncidentManager() {

        incidents = new ArrayList<>();
        rescueTeams = new ArrayList<>();

        priorityCalculator = new PriorityCalculator();
        teamMatcher = new TeamMatcher();
    }

    // Register a new rescue incident
    public RescueIncident registerIncident(
            Animal animal,
            String condition,
            String location,
            boolean immediateDanger,
            String specialRequirements,
            String reporterContact,
            int environmentalRisk) {

        if (animal == null) {
            throw new IllegalArgumentException("Animal information is required.");
        }

        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Location cannot be empty.");
        }

        if (reporterContact == null || reporterContact.isBlank()) {
            throw new IllegalArgumentException("Reporter contact is required.");
        }

        String incidentID = "INC-" +
                UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        RescueIncident incident = new RescueIncident(
                incidentID,
                animal,
                condition,
                location,
                immediateDanger,
                specialRequirements,
                reporterContact
        );

        // Calculate incident priority
        priorityCalculator.assessPriority(incident, environmentalRisk);

        // Store the incident
        incidents.add(incident);

        System.out.println("\nIncident successfully registered!");
        System.out.println("Generated Incident ID: " + incidentID);

        return incident;
    }

    // Add a rescue team
    public void addRescueTeam(RescueTeam team) {

        if (team == null) {
            throw new IllegalArgumentException("Rescue team cannot be null.");
        }

        rescueTeams.add(team);
    }

    // Get all incidents
    public List<RescueIncident> getAllIncidents() {
        return new ArrayList<>(incidents);
    }

    // Get all rescue teams
    public List<RescueTeam> getAllRescueTeams() {
        return new ArrayList<>(rescueTeams);
    }

    // Find an incident using its ID
    public RescueIncident findIncidentByID(String incidentID) {

        for (RescueIncident incident : incidents) {

            if (incident.getIncidentID().equalsIgnoreCase(incidentID)) {
                return incident;
            }
        }

        return null;
    }

    // Display all registered incidents
    public void displayAllIncidents() {

        if (incidents.isEmpty()) {
            System.out.println("No rescue incidents have been registered.");
            return;
        }

        for (RescueIncident incident : incidents) {
            incident.displayIncidentDetails();
        }
    }

    // Find suitable rescue teams for an incident
    public List<RescueTeam> searchSuitableTeams(String incidentID) {

        RescueIncident incident = findIncidentByID(incidentID);

        if (incident == null) {
            throw new IllegalArgumentException("Incident not found.");
        }

        return teamMatcher.findSuitableTeams(incident, rescueTeams);
    }

    // Assign a rescue team to an incident
    public boolean assignRescueTeam(String incidentID, String teamID) {

        RescueIncident incident = findIncidentByID(incidentID);

        if (incident == null) {
            throw new IllegalArgumentException("Incident not found.");
        }

        if (!incident.getStatus().equalsIgnoreCase("Pending Assignment")) {
            throw new IllegalStateException(
                    "This incident cannot be assigned in its current status.");
        }

        RescueTeam selectedTeam = null;

        for (RescueTeam team : rescueTeams) {

            if (team.getTeamID().equalsIgnoreCase(teamID)) {
                selectedTeam = team;
                break;
            }
        }

        if (selectedTeam == null) {
            throw new IllegalArgumentException("Rescue team not found.");
        }

        // Check whether the selected team is suitable
        List<RescueTeam> suitableTeams =
                teamMatcher.findSuitableTeams(incident, rescueTeams);

        if (!suitableTeams.contains(selectedTeam)) {
            throw new IllegalStateException(
                    "The selected team is unavailable or unsuitable.");
        }

        selectedTeam.assignIncident();

        incident.setStatus("Assigned");

        System.out.println("\nRescue team successfully assigned!");
        System.out.println("Incident ID: " + incidentID);
        System.out.println("Team ID: " + teamID);

        return true;
    }

    // Update incident status
    public void updateIncidentStatus(String incidentID, String newStatus) {

        RescueIncident incident = findIncidentByID(incidentID);

        if (incident == null) {
            throw new IllegalArgumentException("Incident not found.");
        }

        if (newStatus == null ||
                !List.of("Pending Assignment", "Assigned",
                                "In Progress", "Completed")
                        .contains(newStatus)) {

            throw new IllegalArgumentException("Invalid incident status.");
        }

        incident.setStatus(newStatus);

        System.out.println("Incident status updated successfully.");
    }
    // Load existing incidents into the manager
    public void loadIncidents(List<RescueIncident> loadedIncidents) {

        for (RescueIncident incident : loadedIncidents) {

            if (findIncidentByID(incident.getIncidentID()) != null) {
                throw new IllegalArgumentException(
                        "Duplicate incident ID: " + incident.getIncidentID());
            }

            incidents.add(incident);
        }
    }

    // Load existing rescue teams into the manager
    public void loadRescueTeams(List<RescueTeam> loadedTeams) {

        for (RescueTeam team : loadedTeams) {

            boolean duplicate = rescueTeams.stream()
                    .anyMatch(existing ->
                            existing.getTeamID().equalsIgnoreCase(team.getTeamID()));

            if (duplicate) {
                throw new IllegalArgumentException(
                        "Duplicate rescue team ID: " + team.getTeamID());
            }

            rescueTeams.add(team);
        }
    }
}