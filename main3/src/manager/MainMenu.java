package manager;

import java.util.Scanner;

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
            System.out.println("4. Exit Application");
            System.out.println("======================================");

            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    System.out.println("Incident registration will be added next.");
                    break;

                case "2":
                    incidentManager.displayAllIncidents();
                    break;

                case "3":
                    System.out.println("Rescue team viewing will be added next.");
                    break;

                case "4":
                    running = false;
                    System.out.println("Thank you for using the Rescue System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}