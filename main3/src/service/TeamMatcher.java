package service;

import model.RescueIncident;
import model.RescueTeam;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TeamMatcher {

    // Find suitable rescue teams
    public List<RescueTeam> findSuitableTeams(
            RescueIncident incident, List<RescueTeam> teams) {

        List<RescueTeam> suitableTeams = new ArrayList<>();

        String animalType = incident.getAnimal()
                .getAnimalType().toLowerCase();

        for (RescueTeam team : teams) {

            // Check team availability
            if (!team.isAvailable()) {
                continue;
            }

            // Check animal compatibility
            boolean animalCompatible = team.getAnimalCategories()
                    .stream()
                    .anyMatch(category ->
                            category.equalsIgnoreCase(animalType));

            if (!animalCompatible) {
                continue;
            }

            // Check required equipment
            if (!hasRequiredEquipment(incident, team)) {
                continue;
            }

            // Check required rescue skills
            if (!hasRequiredSkills(incident, team)) {
                continue;
            }

            suitableTeams.add(team);
        }

        // Prioritise teams with the lowest current workload
        suitableTeams.sort(
                Comparator.comparingInt(RescueTeam::getCurrentIncidents)
        );

        return suitableTeams;
    }

    // Check whether the team has the required equipment
    private boolean hasRequiredEquipment(
            RescueIncident incident, RescueTeam team) {

        String requirement = incident.getSpecialRequirements();

        if (requirement == null || requirement.isBlank()
                || requirement.equalsIgnoreCase("None")) {
            return true;
        }

        return team.getAvailableEquipment()
                .stream()
                .anyMatch(equipment ->
                        equipment.equalsIgnoreCase(requirement));
    }

    // Check whether the team has the required rescue skills
    private boolean hasRequiredSkills(
            RescueIncident incident, RescueTeam team) {

        String condition = incident.getCondition();

        if (condition.equalsIgnoreCase("Injured")) {
            return team.getRescueSkills().stream()
                    .anyMatch(skill ->
                            skill.equalsIgnoreCase("Animal First Aid")
                                    || skill.equalsIgnoreCase("Animal Handling"));
        }

        if (condition.equalsIgnoreCase("Trapped")) {
            return team.getRescueSkills().stream()
                    .anyMatch(skill ->
                            skill.equalsIgnoreCase("Animal Rescue")
                                    || skill.equalsIgnoreCase("Animal Handling"));
        }

        return true;
    }
}