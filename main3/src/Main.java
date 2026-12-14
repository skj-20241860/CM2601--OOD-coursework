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

        System.out.println("\nLoading application data...");

        incidentManager.loadIncidents(fileManager.loadIncidents());
        incidentManager.loadRescueTeams(fileManager.loadTeams());

        System.out.println("\nApplication started successfully!");

        MainMenu mainMenu = new MainMenu(incidentManager, fileManager);

        mainMenu.start();
    }
}