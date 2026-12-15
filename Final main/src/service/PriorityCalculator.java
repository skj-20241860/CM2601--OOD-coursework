package service;

import model.RescueIncident;

public class PriorityCalculator {

    // Calculate incident priority score
    public int calculatePriorityScore(RescueIncident incident,
                                      int environmentalRisk) {

        int score = 0;

        // Assess animal condition
        String condition = incident.getCondition().toLowerCase();

        switch (condition) {
            case "injured":
                score += 30;
                break;

            case "trapped":
                score += 25;
                break;

            case "displaced":
                score += 15;
                break;

            case "abandoned":
                score += 10;
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid animal condition: " + condition);
        }

        // Immediate danger
        if (incident.isImmediateDanger()) {
            score += 40;
        }

        // Number of animals
        score += Math.min(incident.getAnimal().getNumberOfAnimals() * 2, 20);

        // Environmental risk (0-20)
        if (environmentalRisk < 0 || environmentalRisk > 20) {
            throw new IllegalArgumentException(
                    "Environmental risk must be between 0 and 20.");
        }

        score += environmentalRisk;

        return score;
    }

    // Determine priority category
    public String classifyPriority(int score) {

        if (score < 0 || score > 110) {
            throw new IllegalArgumentException("Invalid priority score.");
        }

        if (score >= 75) {
            return "Critical";
        } else if (score >= 55) {
            return "High";
        } else if (score >= 30) {
            return "Medium";
        } else {
            return "Low";
        }
    }

    // Assess and update incident priority
    public void assessPriority(RescueIncident incident,
                               int environmentalRisk) {

        int score = calculatePriorityScore(incident, environmentalRisk);

        String priority = classifyPriority(score);

        incident.setPriority(priority);

        System.out.println("Incident ID: " + incident.getIncidentID());
        System.out.println("Priority Score: " + score);
        System.out.println("Priority Classification: " + priority);
    }
}