package rescue.model;

import rescue.enums.*;
import rescue.exceptions.MissingLocationException;

import java.util.*;
import java.util.stream.Collectors;

public class RescueIncident implements Comparable<RescueIncident>, CsvSerializable {
    private final String incidentId;
    private final Animal animal;
    private final Condition condition;
    private final String location;
    private final int numberOfAnimals;
    private final boolean immediateDanger;
    private final List<Equipment> requiredEquipment = new ArrayList<>();
    private final Person reporter;          // a public Reporter or a Staff member

    private int priorityScore = 0;
    private PriorityLevel priorityLevel = PriorityLevel.LOW;
    private IncidentStatus status = IncidentStatus.PENDING_ASSIGNMENT;
    private RescueTeam assignedTeam;
    private String assignedTeamId = "";     // used only while loading from CSV

    public RescueIncident(String incidentId, Animal animal, Condition condition, String location,
                          int numberOfAnimals, boolean immediateDanger, Person reporter)
            throws MissingLocationException {
        if (location == null || location.isBlank()) {
            throw new MissingLocationException("Location is required for every incident.");
        }
        if (incidentId == null || incidentId.isBlank()) throw new IllegalArgumentException("Incident ID is required.");
        if (numberOfAnimals < 1) throw new IllegalArgumentException("Number of animals must be at least 1.");
        this.incidentId = incidentId.trim();
        this.animal = Objects.requireNonNull(animal, "animal");
        this.condition = Objects.requireNonNull(condition, "condition");
        this.location = location.trim();
        this.numberOfAnimals = numberOfAnimals;
        this.immediateDanger = immediateDanger;
        this.reporter = Objects.requireNonNull(reporter, "reporter");
    }

    public void addRequiredEquipment(Equipment e) { if (!requiredEquipment.contains(e)) requiredEquipment.add(e); }

    // ---- getters ----
    public String getIncidentId() { return incidentId; }
    public Animal getAnimal() { return animal; }
    public Condition getCondition() { return condition; }
    public String getLocation() { return location; }
    public int getNumberOfAnimals() { return numberOfAnimals; }
    public boolean isImmediateDanger() { return immediateDanger; }
    public List<Equipment> getRequiredEquipment() { return Collections.unmodifiableList(requiredEquipment); }
    public Person getReporter() { return reporter; }
    public synchronized int getPriorityScore() { return priorityScore; }
    public synchronized PriorityLevel getPriorityLevel() { return priorityLevel; }
    public synchronized IncidentStatus getStatus() { return status; }
    public synchronized RescueTeam getAssignedTeam() { return assignedTeam; }
    public String getAssignedTeamId() { return assignedTeam != null ? assignedTeam.getTeamId() : assignedTeamId; }
    public void setAssignedTeamId(String id) { this.assignedTeamId = id == null ? "" : id; }

    // ---- state changes (synchronized: several threads may touch one incident) ----
    public synchronized void setPriority(int score, PriorityLevel level) {
        this.priorityScore = score;
        this.priorityLevel = level;
    }

    public synchronized void setStatus(IncidentStatus s) { this.status = s; }

    public synchronized void assignTeam(RescueTeam team) {
        this.assignedTeam = team;
        this.status = IncidentStatus.ASSIGNED;
    }


    @Override
    public int compareTo(RescueIncident other) {
        int c = Integer.compare(other.getPriorityScore(), this.getPriorityScore());
        return c != 0 ? c : this.incidentId.compareTo(other.incidentId);
    }

    @Override
    public String toCsv() {
        String eq = CsvSerializable.clean(requiredEquipment.stream().map(Equipment::getName).collect(Collectors.joining(";")));
        return String.join(",", incidentId, animal.getCategory().name(),
                CsvSerializable.clean(animal.getSpecies()), condition.name(),
                CsvSerializable.clean(location), String.valueOf(numberOfAnimals),
                String.valueOf(immediateDanger), eq,
                CsvSerializable.clean(reporter.getName()), CsvSerializable.clean(reporter.getContact()),
                String.valueOf(getPriorityScore()), getPriorityLevel().name(), getStatus().name(),
                getAssignedTeamId());
    }

    @Override
    public String toString() {
        return String.format("%s | %-8s | %s | %s x%d | %s | danger=%s | score=%d | %s",
                incidentId, getPriorityLevel(), getStatus(), animal, numberOfAnimals, location,
                immediateDanger ? "YES" : "no", getPriorityScore(),
                getAssignedTeamId().isEmpty() ? "no team" : "team " + getAssignedTeamId());
    }
}
