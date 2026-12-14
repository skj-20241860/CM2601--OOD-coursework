package rescue.model;

import rescue.enums.Action;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public class TeamMember extends Staff {
    private static final AtomicInteger COUNTER = new AtomicInteger(1);
    private final String skill;

    public TeamMember(String name, String skill) {
        this(name, "N/A", skill);
    }

    public TeamMember(String name, String contact, String skill) {
        super(name, contact, "TM-" + COUNTER.getAndIncrement());
        this.skill = skill == null ? "" : skill.trim().toLowerCase();
    }

    public String getSkill() { return skill; }

    @Override
    public String getRole() { return "Team Member"; }

    @Override
    public Set<Action> getAllowedActions() {
        Set<Action> actions = super.getAllowedActions();
        actions.add(Action.VIEW_INCIDENTS);
        actions.add(Action.UPDATE_STATUS);
        return Collections.unmodifiableSet(actions);
    }
}
