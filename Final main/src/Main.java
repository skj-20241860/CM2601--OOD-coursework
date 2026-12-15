import manager.IncidentManager;
import manager.FileManager;
import manager.MainMenu;

public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("   URBAN WILDLIFE RESCUE SYSTEM");
        System.out.println("======================================");

        IncidentManager incidentManager = new IncidentManager();
        FileManager fileManager = new FileManager();

        try {

            System.out.println("\nLoading application data...");

            incidentManager.loadIncidents(fileManager.loadIncidents());
            incidentManager.loadRescueTeams(fileManager.loadTeams());

            System.out.println("\nApplication data loaded successfully!");
            System.out.println("Application started successfully!");

        } catch (IllegalStateException e) {

            System.out.println("\nAPPLICATION STARTUP FAILED!");
            System.out.println("Reason: " + e.getMessage());
            System.out.println("Please check your saved CSV files.");

            incidentManager.shutdownExecutor();
            return;
        }

        try {
            MainMenu mainMenu = new MainMenu(incidentManager, fileManager);
            mainMenu.start();

        } finally {
            incidentManager.shutdownExecutor();
        }
    }
}