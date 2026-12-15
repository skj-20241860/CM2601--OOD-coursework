package manager;

import model.Animal;
import model.Bird;
import model.Mammal;
import model.Reptile;
import model.OtherAnimal;
import model.RescueIncident;
import model.RescueTeam;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class MainMenu {

    private IncidentManager incidentManager;
    private FileManager fileManager;
    private Scanner scanner;

    public MainMenu(IncidentManager incidentManager, FileManager fileManager) {
        this.incidentManager = incidentManager;
        this.fileManager = fileManager;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        boolean running = true;

        while (running) {

            System.out.println("\n======================================");
            System.out.println("       URBAN WILDLIFE RESCUE SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Register New Rescue Incident");
            System.out.println("2. View All Incidents");
            System.out.println("3. View Rescue Teams");
            System.out.println("4. Register New Rescue Team");
            System.out.println("5. Find Suitable Rescue Teams");
            System.out.println("6. Assign Rescue Team");
            System.out.println("7. Update Incident Status");
            System.out.println("8. Process Multiple Incidents Concurrently");
            System.out.println("9. Generate Completed and Pending Reports");
            System.out.println("10. Exit Application");
            System.out.println("======================================");

            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    registerNewIncident();
                    break;

                case "2":
                    incidentManager.displayAllIncidents();
                    break;

                case "3":
                    incidentManager.displayAllRescueTeams();
                    break;

                case "4":
                    registerNewRescueTeam();
                    break;

                case "5":
                    findSuitableRescueTeams();
                    break;

                case "6":
                    assignRescueTeam();
                    break;

                case "7":
                    updateIncidentStatus();
                    break;

                case "8":
                    processMultipleIncidents();
                    break;

                case "9":
                    fileManager.generateIncidentReports(
                            incidentManager.getAllIncidents()
                    );
                    break;

                case "10":
                    incidentManager.shutdownExecutor();
                    System.out.println("Thank you for using the Urban Wildlife Rescue Coordination System!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void registerNewIncident() {

        try {
            System.out.println("\n===== REGISTER NEW RESCUE INCIDENT =====");

            System.out.print("Enter animal type (Bird, Mammal, Reptile, Other): ");
            String animalType = scanner.nextLine().trim();

            if (!List.of("Bird", "Mammal", "Reptile", "Other").contains(animalType)) {
                System.out.println("Invalid animal type.");
                return;
            }

            System.out.print("Enter number of animals: ");
            int numberOfAnimals = Integer.parseInt(scanner.nextLine());

            if (numberOfAnimals <= 0) {
                System.out.println("Number of animals must be greater than zero.");
                return;
            }

            System.out.print("Enter condition (Injured, Trapped, Displaced, Abandoned): ");
            String condition = scanner.nextLine().trim();

            if (!List.of("Injured", "Trapped", "Displaced", "Abandoned").contains(condition)) {
                System.out.println("Invalid condition. Please enter Injured, Trapped, Displaced, or Abandoned.");
                return;
            }

            System.out.print("Enter rescue location: ");
            String location = scanner.nextLine().trim();

            if (location.isEmpty()) {
                System.out.println("Location cannot be empty.");
                return;
            }

            System.out.print("Is the animal in immediate danger? (yes/no): ");
            String dangerAnswer = scanner.nextLine().trim();

            if (!dangerAnswer.equalsIgnoreCase("yes")
                    && !dangerAnswer.equalsIgnoreCase("no")) {
                System.out.println("Please enter yes or no.");
                return;
            }

            boolean immediateDanger = dangerAnswer.equalsIgnoreCase("yes");

            System.out.print("Enter special equipment or requirements (or None): ");
            String specialRequirements = scanner.nextLine().trim();

            System.out.print("Enter reporter contact number: ");
            String reporterContact = scanner.nextLine().trim();

            if (reporterContact.isEmpty()) {
                System.out.println("Reporter contact cannot be empty.");
                return;
            }

            System.out.print("Enter environmental risk (0-20): ");
            int environmentalRisk = Integer.parseInt(scanner.nextLine());

            if (environmentalRisk < 0 || environmentalRisk > 20) {
                System.out.println("Environmental risk must be between 0 and 20.");
                return;
            }

            Animal animal;

            if (animalType.equals("Bird")) {
                animal = new Bird(numberOfAnimals);

            } else if (animalType.equals("Mammal")) {
                animal = new Mammal(numberOfAnimals);

            } else if (animalType.equals("Reptile")) {
                animal = new Reptile(numberOfAnimals);

            } else {
                animal = new OtherAnimal(numberOfAnimals);
            }

            RescueIncident incident = incidentManager.registerIncident(
                    animal,
                    condition,
                    location,
                    immediateDanger,
                    specialRequirements,
                    reporterContact,
                    environmentalRisk
            );

            fileManager.saveIncidents(incidentManager.getAllIncidents());

            System.out.println("\nIncident registration completed!");
            System.out.println("Incident ID: " + incident.getIncidentID());
            System.out.println("Priority: " + incident.getPriority());

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }

    private void registerNewRescueTeam() {

        try {
            System.out.println("\n===== REGISTER NEW RESCUE TEAM =====");

            System.out.print("Enter Team ID: ");
            String teamID = scanner.nextLine().trim();

            System.out.print("Enter team members (separate names with commas): ");
            List<String> teamMembers = new ArrayList<>(
                    List.of(scanner.nextLine().split(","))
            );

            System.out.print("Enter animal categories (Bird, Mammal, Reptile, Other): ");
            List<String> animalCategories = new ArrayList<>(
                    List.of(scanner.nextLine().split(","))
            );

            System.out.print("Enter rescue skills (separate with commas): ");
            List<String> rescueSkills = new ArrayList<>(
                    List.of(scanner.nextLine().split(","))
            );

            System.out.print("Enter available equipment (separate with commas): ");
            List<String> availableEquipment = new ArrayList<>(
                    List.of(scanner.nextLine().split(","))
            );

            System.out.print("Enter maximum simultaneous incidents: ");
            int maximumIncidents = Integer.parseInt(scanner.nextLine());

            if (maximumIncidents <= 0) {
                System.out.println("Maximum incidents must be greater than zero.");
                return;
            }

            RescueTeam team = new RescueTeam(
                    teamID,
                    teamMembers,
                    animalCategories,
                    rescueSkills,
                    availableEquipment,
                    maximumIncidents
            );

            incidentManager.addRescueTeam(team);

            fileManager.saveTeams(incidentManager.getAllRescueTeams());

            System.out.println("\nRescue team registered successfully!");
            System.out.println("Team ID: " + teamID);

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");

        } catch (IllegalArgumentException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }

    private void findSuitableRescueTeams() {

        try {
            System.out.println("\n===== FIND SUITABLE RESCUE TEAMS =====");

            System.out.print("Enter Incident ID: ");
            String incidentID = scanner.nextLine().trim();

            List<RescueTeam> suitableTeams =
                    incidentManager.searchSuitableTeams(incidentID);

            if (suitableTeams.isEmpty()) {
                System.out.println("\nNo suitable rescue teams found.");
                System.out.println("Incident remains pending assignment.");
                return;
            }

            System.out.println("\nSuitable Rescue Teams Found:");

            for (RescueTeam team : suitableTeams) {
                System.out.println("\n----------------------------");
                team.displayTeamDetails();
            }

            System.out.println("\nTotal suitable teams: " + suitableTeams.size());

        } catch (IllegalArgumentException e) {
            System.out.println("Search failed: " + e.getMessage());
        }
    }

    private void assignRescueTeam() {

        try {
            System.out.println("\n===== ASSIGN RESCUE TEAM =====");

            System.out.print("Enter Incident ID: ");
            String incidentID = scanner.nextLine().trim();

            List<RescueTeam> suitableTeams =
                    incidentManager.searchSuitableTeams(incidentID);

            if (suitableTeams.isEmpty()) {
                System.out.println("No suitable rescue teams available.");
                return;
            }

            System.out.println("\nSuitable Teams:");

            for (RescueTeam team : suitableTeams) {
                System.out.println("Team ID: " + team.getTeamID());
                System.out.println("Members: " + team.getTeamMembers());
                System.out.println();
            }

            System.out.print("Enter the Team ID you want to assign: ");
            String teamID = scanner.nextLine().trim();

            boolean assigned =
                    incidentManager.assignRescueTeam(incidentID, teamID);

            if (assigned) {
                fileManager.saveIncidents(incidentManager.getAllIncidents());
                fileManager.saveTeams(incidentManager.getAllRescueTeams());

                System.out.println("Rescue team assignment saved successfully!");
            }

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Assignment failed: " + e.getMessage());
        }
    }

    private void updateIncidentStatus() {

        System.out.println("\n----- UPDATE INCIDENT STATUS -----");

        System.out.print("Enter Incident ID: ");
        String incidentID = scanner.nextLine();

        System.out.println("\nAvailable Status Options:");
        System.out.println("1. Assigned");
        System.out.println("2. In Progress");
        System.out.println("3. Completed");

        System.out.print("Select new status (1-3): ");
        String choice = scanner.nextLine();

        String newStatus;

        switch (choice) {
            case "1":
                newStatus = "Assigned";
                break;

            case "2":
                newStatus = "In Progress";
                break;

            case "3":
                newStatus = "Completed";
                break;

            default:
                System.out.println("Invalid status selection.");
                return;
        }

        try {
            incidentManager.updateIncidentStatus(incidentID, newStatus);

            fileManager.saveIncidents(incidentManager.getAllIncidents());
            fileManager.saveTeams(incidentManager.getAllRescueTeams());

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void processMultipleIncidents() {

        try {
            System.out.println("\n===== CONCURRENT INCIDENT PROCESSING =====");

            System.out.print("How many incidents do you want to process? ");
            int numberOfIncidents = Integer.parseInt(scanner.nextLine());

            if (numberOfIncidents <= 0) {
                System.out.println("Enter a number greater than zero.");
                return;
            }

            List<RescueIncident> incidentsToAssess = new ArrayList<>();
            List<Integer> environmentalRisks = new ArrayList<>();

            for (int i = 0; i < numberOfIncidents; i++) {

                System.out.println("\nIncident " + (i + 1));

                System.out.print("Enter Incident ID: ");
                String incidentID = scanner.nextLine().trim();

                RescueIncident incident =
                        incidentManager.findIncidentByID(incidentID);

                if (incident == null) {
                    System.out.println("Incident not found: " + incidentID);
                    return;
                }

                System.out.print("Enter environmental risk (0-20): ");
                int risk = Integer.parseInt(scanner.nextLine());

                if (risk < 0 || risk > 20) {
                    System.out.println("Environmental risk must be between 0 and 20.");
                    return;
                }

                incidentsToAssess.add(incident);
                environmentalRisks.add(risk);
            }

            incidentManager.assessPrioritiesConcurrently(
                    incidentsToAssess,
                    environmentalRisks
            );

            fileManager.saveIncidents(incidentManager.getAllIncidents());

            System.out.println("\nConcurrent processing completed successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers.");

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Processing failed: " + e.getMessage());
        }
    }
}