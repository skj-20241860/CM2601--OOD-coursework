package rescue.model;

import rescue.enums.Action;

import java.util.EnumSet;
import java.util.Set;


public abstract class Staff extends Person {
    private final String staffId;

    protected Staff(String name, String contact, String staffId) {
        super(name, contact);
        this.staffId = staffId;
    }

    public String getStaffId() { return staffId; }


    @Override
    public Set<Action> getAllowedActions() {
        return EnumSet.of(Action.REPORT_INCIDENT);
    }
}
