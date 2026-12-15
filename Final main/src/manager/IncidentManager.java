package manager;

import exceptions.RescueSystemException;
import model.Animal;
import model.RescueIncident;
import model.RescueTeam;
import service.PriorityCalculator;
import service.TeamMatcher;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class IncidentManager {

    private List<RescueIncident> incidents;
    private List<RescueTeam> rescueTeams;
    private PriorityCalculator priorityCalculator;
    private TeamMatcher teamMatcher;
    private ExecutorService priorityExecutor;
    private int nextIncidentNumber;

    public IncidentManager() {
        incidents = new ArrayList<>();
        rescueTeams = new ArrayList<>();
        priorityCalculator = new PriorityCalculator();
        teamMatcher = new TeamMatcher();
        priorityExecutor = Executors.newFixedThreadPool(4);
        nextIncidentNumber = 1;
    }

    private String generateIncidentID() {
        String incidentID = String.format("A%03d", nextIncidentNumber);
        nextIncidentNumber++;
        return incidentID;
    }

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

        if (environmentalRisk < 0 || environmentalRisk > 20) {
            throw new IllegalArgumentException(
                    "Environmental risk must be between 0 and 20.");
        }

        String incidentID = generateIncidentID();

        RescueIncident incident = new RescueIncident(
                incidentID,
                animal,
                condition,
                location,
                immediateDanger,
                specialRequirements,
                reporterContact
        );

        try {
            Future<?> assessment = priorityExecutor.submit(
                    () -> priorityCalculator.assessPriority(
                            incident, environmentalRisk)
            );

            assessment.get();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RescueSystemException(
                    "Priority assessment was interrupted.", e);

        } catch (Exception e) {
            throw new RescueSystemException(
                    "Unable to complete priority assessment.", e);
        }

        incidents.add(incident);

        System.out.println("Incident successfully registered!");
        System.out.println("Generated Incident ID: " + incidentID);

        return incident;
    }

    public void assessPrioritiesConcurrently(
            List<RescueIncident> incidentsToAssess,
            List<Integer> environmentalRisks) {

        if (incidentsToAssess == null ||
                environmentalRisks == null ||
                incidentsToAssess.size() != environmentalRisks.size()) {

            throw new IllegalArgumentException(
                    "Incident and environmental risk lists must match.");
        }

        List<Future<?>> assessmentTasks = new ArrayList<>();

        for (int i = 0; i < incidentsToAssess.size(); i++) {

            RescueIncident incident = incidentsToAssess.get(i);
            int environmentalRisk = environmentalRisks.get(i);

            if (incident == null) {
                throw new IllegalArgumentException(
                        "Incident information cannot be null.");
            }

            if (environmentalRisk < 0 || environmentalRisk > 20) {
                throw new IllegalArgumentException(
                        "Environmental risk must be between 0 and 20.");
            }

            Future<?> task = priorityExecutor.submit(
                    () -> priorityCalculator.assessPriority(
                            incident, environmentalRisk)
            );

            assessmentTasks.add(task);
        }

        try {
            for (Future<?> task : assessmentTasks) {
                task.get();
            }

            System.out.println(
                    "All incident priority assessments completed.");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RescueSystemException(
                    "Concurrent priority assessment was interrupted.", e);

        } catch (Exception e) {
            throw new RescueSystemException(
                    "One or more priority assessments failed.", e);
        }
    }

    public void addRescueTeam(RescueTeam team) {

        if (team == null) {
            throw new IllegalArgumentException(
                    "Rescue team cannot be null.");
        }

        boolean duplicate = rescueTeams.stream()
                .anyMatch(existing ->
                        existing.getTeamID().equalsIgnoreCase(team.getTeamID()));

        if (duplicate) {
            throw new IllegalArgumentException(
                    "Duplicate rescue team ID.");
        }

        rescueTeams.add(team);
    }

    public List<RescueIncident> getAllIncidents() {
        return new ArrayList<>(incidents);
    }

    public List<RescueTeam> getAllRescueTeams() {
        return new ArrayList<>(rescueTeams);
    }

    public RescueIncident findIncidentByID(String incidentID) {

        for (RescueIncident incident : incidents) {
            if (incident.getIncidentID().equalsIgnoreCase(incidentID)) {
                return incident;
            }
        }

        return null;
    }

    public void displayAllIncidents() {

        if (incidents.isEmpty()) {
            System.out.println(
                    "No rescue incidents have been registered.");
            return;
        }

        for (RescueIncident incident : incidents) {
            incident.displayIncidentDetails();
        }
    }

    public List<RescueTeam> searchSuitableTeams(String incidentID) {

        RescueIncident incident = findIncidentByID(incidentID);

        if (incident == null) {
            throw new IllegalArgumentException("Incident not found.");
        }

        return teamMatcher.findSuitableTeams(incident, rescueTeams);
    }

    public boolean assignRescueTeam(String incidentID, String teamID) {

        RescueIncident incident = findIncidentByID(incidentID);

        if (incident == null) {
            throw new IllegalArgumentException("Incident not found.");
        }

        if (!incident.getStatus().equalsIgnoreCase("Pending Assignment")) {
            throw new RescueSystemException(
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

        List<RescueTeam> suitableTeams =
                teamMatcher.findSuitableTeams(incident, rescueTeams);

        if (!suitableTeams.contains(selectedTeam)) {
            throw new RescueSystemException(
                    "The selected team is unavailable or unsuitable.");
        }

        selectedTeam.assignIncident();

        incident.setAssignedTeamID(teamID);
        incident.setStatus("Assigned");

        System.out.println("Rescue team successfully assigned!");
        System.out.println("Incident ID: " + incidentID);
        System.out.println("Team ID: " + teamID);

        return true;
    }

    public void updateIncidentStatus(
            String incidentID, String newStatus) {

        RescueIncident incident = findIncidentByID(incidentID);

        if (incident == null) {
            throw new IllegalArgumentException("Incident not found.");
        }

        if (newStatus == null ||
                !List.of("Pending Assignment", "Assigned",
                        "In Progress", "Completed").contains(newStatus)) {

            throw new IllegalArgumentException(
                    "Invalid incident status.");
        }

        if (incident.getStatus().equalsIgnoreCase("Completed")) {
            throw new RescueSystemException(
                    "This incident is already completed.");
        }

        if (newStatus.equalsIgnoreCase("Completed")) {

            String assignedTeamID = incident.getAssignedTeamID();

            if (assignedTeamID == null || assignedTeamID.isBlank()) {
                throw new RescueSystemException(
                        "This incident has no assigned rescue team.");
            }

            RescueTeam assignedTeam = null;

            for (RescueTeam team : rescueTeams) {
                if (team.getTeamID().equalsIgnoreCase(assignedTeamID)) {
                    assignedTeam = team;
                    break;
                }
            }

            if (assignedTeam == null) {
                throw new RescueSystemException(
                        "Assigned rescue team not found.");
            }

            assignedTeam.completeIncident();
        }

        incident.setStatus(newStatus);

        System.out.println("Incident status updated successfully.");
    }

    public void loadIncidents(List<RescueIncident> loadedIncidents) {

        for (RescueIncident incident : loadedIncidents) {

            if (findIncidentByID(incident.getIncidentID()) != null) {
                throw new IllegalArgumentException(
                        "Duplicate incident ID: " +
                                incident.getIncidentID());
            }

            incidents.add(incident);

            String existingID = incident.getIncidentID();

            if (existingID != null && existingID.matches("A\\d+")) {

                int existingNumber =
                        Integer.parseInt(existingID.substring(1));

                if (existingNumber >= nextIncidentNumber) {
                    nextIncidentNumber = existingNumber + 1;
                }
            }
        }
    }

    public void loadRescueTeams(List<RescueTeam> loadedTeams) {

        for (RescueTeam team : loadedTeams) {

            boolean duplicate = rescueTeams.stream()
                    .anyMatch(existing ->
                            existing.getTeamID().equalsIgnoreCase(
                                    team.getTeamID()));

            if (duplicate) {
                throw new IllegalArgumentException(
                        "Duplicate rescue team ID: " + team.getTeamID());
            }

            rescueTeams.add(team);
        }
    }

    public void displayAllRescueTeams() {

        if (rescueTeams.isEmpty()) {
            System.out.println("No rescue teams have been registered.");
            return;
        }

        for (RescueTeam team : rescueTeams) {
            team.displayTeamDetails();
        }
    }

    public void shutdownExecutor() {
        priorityExecutor.shutdown();
    }
}