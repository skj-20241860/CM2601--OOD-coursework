package rescue.model;

import rescue.enums.*;
import rescue.exceptions.InvalidTeamException;

import java.util.*;
import java.util.stream.Collectors;

public class RescueTeam implements CsvSerializable {
    private final String teamId;
    private final List<TeamMember> members = new ArrayList<>();
    private final Set<AnimalType> animalCategories = EnumSet.noneOf(AnimalType.class);
    private final Set<String> skills = new HashSet<>();
    private final List<Equipment> equipment = new ArrayList<>();
    private TeamStatus status = TeamStatus.AVAILABLE;
    private final int maxSimultaneousIncidents;
    private int currentWorkload = 0;

    public RescueTeam(String teamId, int maxSimultaneousIncidents) throws InvalidTeamException {
        if (teamId == null || teamId.isBlank()) throw new InvalidTeamException("Team ID must not be empty.");
        if (maxSimultaneousIncidents < 1) throw new InvalidTeamException("Max simultaneous incidents must be at least 1.");
        this.teamId = teamId.trim().toUpperCase();
        this.maxSimultaneousIncidents = maxSimultaneousIncidents;
    }

    // ---- builders / setters ----
    public void addMember(TeamMember m) { members.add(m); }
    public void addCategory(AnimalType t) { animalCategories.add(t); }
    public void addSkill(String s) { if (s != null && !s.isBlank()) skills.add(s.trim().toLowerCase()); }
    public void addEquipment(Equipment e) { if (!equipment.contains(e)) equipment.add(e); }
    public synchronized void setStatus(TeamStatus s) { this.status = s; }

    // ---- queries ----
    public String getTeamId() { return teamId; }
    public List<TeamMember> getMembers() { return Collections.unmodifiableList(members); }
    public Set<AnimalType> getAnimalCategories() { return Collections.unmodifiableSet(animalCategories); }
    public Set<String> getSkills() { return Collections.unmodifiableSet(skills); }
    public List<Equipment> getEquipment() { return Collections.unmodifiableList(equipment); }
    public synchronized TeamStatus getStatus() { return status; }
    public int getMaxSimultaneousIncidents() { return maxSimultaneousIncidents; }
    public synchronized int getCurrentWorkload() { return currentWorkload; }

    public synchronized boolean isAvailable() {
        return status == TeamStatus.AVAILABLE && currentWorkload < maxSimultaneousIncidents;
    }

    public boolean canHandle(AnimalType type) { return animalCategories.contains(type); }

    /** Overloaded version: check by text, e.g. canHandle("bird"). */
    public boolean canHandle(String typeText) {
        try { return canHandle(AnimalType.fromString(typeText)); }
        catch (Exception e) { return false; }
    }

    public boolean hasEquipment(List<Equipment> required) { return equipment.containsAll(required); }

    public synchronized void addIncident() {
        currentWorkload++;
        if (currentWorkload >= maxSimultaneousIncidents && status == TeamStatus.AVAILABLE) {
            status = TeamStatus.ASSIGNED;
        }
    }

    public synchronized void releaseIncident() {
        if (currentWorkload > 0) currentWorkload--;
        if (status == TeamStatus.ASSIGNED && currentWorkload < maxSimultaneousIncidents) {
            status = TeamStatus.AVAILABLE;
        }
    }

    @Override
    public String toCsv() {
        String mem = CsvSerializable.clean(members.stream().map(m -> m.getName() + ":" + m.getSkill())
                .collect(Collectors.joining(";")));
        String cats = animalCategories.stream().map(Enum::name).collect(Collectors.joining(";"));
        String sk = CsvSerializable.clean(String.join(";", skills));
        String eq = CsvSerializable.clean(equipment.stream().map(Equipment::getName).collect(Collectors.joining(";")));
        return String.join(",", teamId, mem, cats, sk, eq, getStatus().name(),
                String.valueOf(maxSimultaneousIncidents));
    }

    @Override
    public String toString() {
        return String.format("%s | %s | skills=%s | equipment=%s | %s | load %d/%d",
                teamId, animalCategories, skills, equipment, getStatus(), getCurrentWorkload(), maxSimultaneousIncidents);
    }
}
