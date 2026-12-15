package threading;

import service.PriorityCalculator;
import service.TeamMatcher;
import model.RescueIncident;
import service.PriorityCalculator;
import threading.PriorityAssessmentTask;

public class PriorityAssessmentTask implements Runnable {

    private RescueIncident incident;
    private int environmentalRisk;
    private PriorityCalculator priorityCalculator;

    // Constructor
    public PriorityAssessmentTask(RescueIncident incident,
                                  int environmentalRisk) {

        this.incident = incident;
        this.environmentalRisk = environmentalRisk;
        this.priorityCalculator = new PriorityCalculator();
    }

    // Execute priority assessment in a separate thread
    @Override
    public void run() {

        try {

            System.out.println(
                    Thread.currentThread().getName()
                            + " is processing incident "
                            + incident.getIncidentID()
            );

            priorityCalculator.assessPriority(
                    incident,
                    environmentalRisk
            );

            System.out.println(
                    Thread.currentThread().getName()
                            + " completed incident "
                            + incident.getIncidentID()
            );

        } catch (Exception e) {

            System.out.println(
                    "Error processing incident "
                            + incident.getIncidentID()
                            + ": " + e.getMessage()
            );
        }
    }
}