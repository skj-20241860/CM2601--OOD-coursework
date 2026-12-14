package manager;

import model.Animal;
import model.RescueIncident;
import model.RescueTeam;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String INCIDENT_FILE = "data/incidents.csv";
    private static final String TEAM_FILE = "data/rescue_teams.csv";

    // Save incident information to CSV
    public void saveIncidents(List<RescueIncident> incidents) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(INCIDENT_FILE))) {

            writer.println("IncidentID,AnimalType,NumberOfAnimals,Condition,Location,ImmediateDanger,SpecialRequirements,ReporterContact,Priority,Status");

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
                        incident.getStatus()
                );

                writer.println(line);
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

            String line;
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 10) {
                    throw new IOException("Invalid incident CSV data.");
                }

                Animal animal = new Animal(
                        data[1],
                        Integer.parseInt(data[2])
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

                incidents.add(incident);
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading incidents: " + e.getMessage());
        }

        return incidents;
    }

    // Save rescue team information to CSV
    public void saveTeams(List<RescueTeam> teams) {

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

            String line;
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 8) {
                    throw new IOException("Invalid rescue team CSV data.");
                }

                RescueTeam team = new RescueTeam(
                        data[0],
                        List.of(data[1].split(";")),
                        List.of(data[2].split(";")),
                        List.of(data[3].split(";")),
                        List.of(data[4].split(";")),
                        Integer.parseInt(data[6])
                );

                team.setStatus(data[5]);

                teams.add(team);
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading teams: " + e.getMessage());
        }

        return teams;
    }
}