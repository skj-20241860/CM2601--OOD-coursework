package manager;

import model.Animal;
import model.RescueIncident;
import model.RescueTeam;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileManager {

    private static final String INCIDENT_FILE = "data/incidents.csv";
    private static final String TEAM_FILE = "data/rescue_teams.csv";

    // Create the data directory if it does not exist
    private void createDataDirectory() {

        File directory = new File("data");

        if (!directory.exists() && !directory.mkdirs()) {
            throw new IllegalStateException("Unable to create data directory.");
        }
    }

    // Save incident information to CSV
    public void saveIncidents(List<RescueIncident> incidents) {

        createDataDirectory();

        try (PrintWriter writer = new PrintWriter(new FileWriter(INCIDENT_FILE))) {

            writer.println("IncidentID,AnimalType,NumberOfAnimals,Condition,Location,ImmediateDanger,SpecialRequirements,ReporterContact,Priority,Status,AssignedTeamID");

            for (RescueIncident incident : incidents) {

                String line = String.join(",",
                        incident.getIncidentID(),
                        incident.getAnimal().getAnimalType(),
                        String.valueOf(incident.getAnimal().getNumberOfAnimals()),
                        incident.getCondition(),
                        incident.getLocation(),
                        String.valueOf(incident.isImmediateDanger()),
                        incident.getSpecialRequirements(),
                        incident.getReporterContact(),
                        incident.getPriority(),
                        incident.getStatus(),
                        incident.getAssignedTeamID()
                );

                writer.println(line);
            }

            if (writer.checkError()) {
                throw new IOException("An error occurred while writing incident data.");
            }

            System.out.println("Incident data saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving incidents: " + e.getMessage());
        }
    }

    // Load incident information from CSV
    public List<RescueIncident> loadIncidents() {

        List<RescueIncident> incidents = new ArrayList<>();

        File file = new File(INCIDENT_FILE);

        if (!file.exists()) {
            return incidents;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String header = reader.readLine();

            if (header == null) {
                throw new IOException("Incident CSV file is empty.");
            }

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 10 && data.length != 11) {
                    throw new IOException("Invalid incident CSV data.");
                }

                // Validate required fields
                if (data[0].trim().isEmpty() ||
                        data[1].trim().isEmpty() ||
                        data[3].trim().isEmpty() ||
                        data[4].trim().isEmpty() ||
                        data[7].trim().isEmpty() ||
                        data[8].trim().isEmpty() ||
                        data[9].trim().isEmpty()) {

                    throw new IOException("Missing required incident information.");
                }

                // Validate animal type
                if (!List.of("Bird", "Mammal", "Reptile", "Other")
                        .contains(data[1].trim())) {
                    throw new IOException("Invalid animal type in incident CSV.");
                }

                // Validate immediate danger value
                if (!data[5].equalsIgnoreCase("true") &&
                        !data[5].equalsIgnoreCase("false")) {

                    throw new IOException("Invalid immediate danger value in CSV.");
                }

                int numberOfAnimals = Integer.parseInt(data[2]);

                if (numberOfAnimals <= 0) {
                    throw new IOException("Invalid animal count in CSV.");
                }

                Animal animal = new Animal(
                        data[1],
                        numberOfAnimals
                );

                RescueIncident incident = new RescueIncident(
                        data[0],
                        animal,
                        data[3],
                        data[4],
                        Boolean.parseBoolean(data[5]),
                        data[6],
                        data[7]
                );

                incident.setPriority(data[8]);
                incident.setStatus(data[9]);

                // Restore assigned team ID if available
                if (data.length == 11) {
                    incident.setAssignedTeamID(data[10]);
                }

                incidents.add(incident);
            }

        } catch (IOException | NumberFormatException e) {
            throw new IllegalStateException(
                    "Unable to load incident data: " + e.getMessage(), e);
        }

        return incidents;
    }

    // Save rescue team information to CSV
    public void saveTeams(List<RescueTeam> teams) {

        createDataDirectory();

        try (PrintWriter writer = new PrintWriter(new FileWriter(TEAM_FILE))) {

            writer.println("TeamID,Members,AnimalCategories,RescueSkills,Equipment,Status,MaximumIncidents,CurrentIncidents");

            for (RescueTeam team : teams) {

                String line = String.join(",",
                        team.getTeamID(),
                        String.join(";", team.getTeamMembers()),
                        String.join(";", team.getAnimalCategories()),
                        String.join(";", team.getRescueSkills()),
                        String.join(";", team.getAvailableEquipment()),
                        team.getStatus(),
                        String.valueOf(team.getMaximumIncidents()),
                        String.valueOf(team.getCurrentIncidents())
                );

                writer.println(line);
            }

            if (writer.checkError()) {
                throw new IOException("An error occurred while writing rescue team data.");
            }

            System.out.println("Rescue team data saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving teams: " + e.getMessage());
        }
    }

    // Load rescue team information from CSV
    public List<RescueTeam> loadTeams() {

        List<RescueTeam> teams = new ArrayList<>();

        File file = new File(TEAM_FILE);

        if (!file.exists()) {
            return teams;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String header = reader.readLine();

            if (header == null) {
                throw new IOException("Rescue team CSV file is empty.");
            }

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 8) {
                    throw new IOException("Invalid rescue team CSV data.");
                }

                // Validate required fields
                if (data[0].trim().isEmpty() ||
                        data[1].trim().isEmpty() ||
                        data[2].trim().isEmpty() ||
                        data[5].trim().isEmpty()) {

                    throw new IOException("Missing required rescue team information.");
                }

                // Validate team status
                if (!data[5].equalsIgnoreCase("Available") &&
                        !data[5].equalsIgnoreCase("Assigned") &&
                        !data[5].equalsIgnoreCase("Unavailable")) {

                    throw new IOException("Invalid rescue team status in CSV.");
                }

                int maximumIncidents = Integer.parseInt(data[6]);
                int currentIncidents = Integer.parseInt(data[7]);

                if (maximumIncidents <= 0 ||
                        currentIncidents < 0 ||
                        currentIncidents > maximumIncidents) {

                    throw new IOException("Invalid team workload in CSV data.");
                }

                RescueTeam team = new RescueTeam(
                        data[0],
                        List.of(data[1].split(";")),
                        List.of(data[2].split(";")),
                        List.of(data[3].split(";")),
                        List.of(data[4].split(";")),
                        maximumIncidents
                );

                // Restore the team's current workload
                for (int i = 0; i < currentIncidents; i++) {
                    team.assignIncident();
                }

                team.setStatus(data[5]);

                teams.add(team);
            }

        } catch (IOException | NumberFormatException e) {
            throw new IllegalStateException(
                    "Unable to load rescue team data: " + e.getMessage(), e);
        }

        return teams;
    }

    // Generate completed and pending incident reports
    public void generateIncidentReports(List<RescueIncident> incidents) {

        List<RescueIncident> completedIncidents = new ArrayList<>();
        List<RescueIncident> pendingIncidents = new ArrayList<>();

        for (RescueIncident incident : incidents) {

            if (incident.getStatus().equalsIgnoreCase("Completed")) {
                completedIncidents.add(incident);
            }

            if (incident.getStatus().equalsIgnoreCase("Pending Assignment")) {
                pendingIncidents.add(incident);
            }
        }

        generateReport(
                "data/completed_incidents_report.txt",
                "COMPLETED RESCUE INCIDENTS REPORT",
                completedIncidents
        );

        generateReport(
                "data/pending_incidents_report.txt",
                "PENDING RESCUE INCIDENTS REPORT",
                pendingIncidents
        );

        System.out.println("\nIncident reports generated successfully.");
        System.out.println("Completed incidents report: data/completed_incidents_report.txt");
        System.out.println("Pending incidents report: data/pending_incidents_report.txt");
    }

    // Write incident information into a report file
    private void generateReport(
            String fileName,
            String reportTitle,
            List<RescueIncident> incidents) {

        createDataDirectory();

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {

            writer.println("==============================================");
            writer.println("       " + reportTitle);
            writer.println("==============================================");

            writer.println("Report Generated: " +
                    LocalDateTime.now().format(
                            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            writer.println("Total Incidents: " + incidents.size());

            writer.println();

            if (incidents.isEmpty()) {

                writer.println("No incidents found in this category.");

            } else {

                for (RescueIncident incident : incidents) {

                    writer.println("----------------------------------------------");
                    writer.println("Incident ID: " + incident.getIncidentID());
                    writer.println("Animal Type: " +
                            incident.getAnimal().getAnimalType());
                    writer.println("Number of Animals: " +
                            incident.getAnimal().getNumberOfAnimals());
                    writer.println("Condition: " + incident.getCondition());
                    writer.println("Location: " + incident.getLocation());
                    writer.println("Immediate Danger: " +
                            incident.isImmediateDanger());
                    writer.println("Special Requirements: " +
                            incident.getSpecialRequirements());
                    writer.println("Reporter Contact: " +
                            incident.getReporterContact());
                    writer.println("Priority: " + incident.getPriority());
                    writer.println("Status: " + incident.getStatus());
                    writer.println("Assigned Team ID: " +
                            incident.getAssignedTeamID());

                    writer.println("----------------------------------------------");
                    writer.println();
                }
            }

            writer.println("============== END OF REPORT ==============");

            if (writer.checkError()) {
                throw new IOException("An error occurred while writing the report.");
            }

        } catch (IOException e) {
            System.out.println("Error generating report: " + e.getMessage());
        }
    }
}