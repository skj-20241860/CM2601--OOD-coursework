package rescue.model;

import rescue.enums.Action;
import rescue.exceptions.RescueException;
import rescue.service.IncidentManager;

import java.util.Collections;
import java.util.Set;

public class RescueCoordinator extends Staff {
    private final String coordinatorId;
    private final IncidentManager manager;

    public RescueCoordinator(String name, String contact, String coordinatorId, IncidentManager manager) {
        super(name, contact, coordinatorId);
        this.coordinatorId = coordinatorId;
        this.manager = manager;
    }

    public String getCoordinatorId() { return coordinatorId; }

    @Override
    public String getRole() { return "Rescue Coordinator"; }

    @Override
    public Set<Action> getAllowedActions() {
        Set<Action> actions = super.getAllowedActions();
        actions.add(Action.VIEW_INCIDENTS);
        actions.add(Action.REGISTER_TEAM);
        actions.add(Action.SEARCH_TEAMS);
        actions.add(Action.ASSIGN_TEAM);
        actions.add(Action.UPDATE_STATUS);
        actions.add(Action.GENERATE_REPORT);
        actions.add(Action.VIEW_TEAMS);
        actions.add(Action.CONCURRENCY_DEMO);
        return Collections.unmodifiableSet(actions);
    }

    public void assignTeam(String incidentId, String teamId) throws RescueException {
        manager.assignTeam(incidentId, teamId);
    }

    public void generateReport() throws RescueException {
        manager.generateReport();
    }
}
