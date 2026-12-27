public class EventLead extends Member {
    private final String assignedEvent;

    public EventLead(String id, String name, String department, int year, String assignedEvent) {
        super(id, name, department, year);
        this.assignedEvent = (assignedEvent == null || assignedEvent.trim().isEmpty())
                ? "General Events"
                : assignedEvent.trim();
    }

    public String getAssignedEvent() {
        return assignedEvent;
    }

    @Override
    public String getRole() {
        return "Event Lead";
    }

    @Override
    public String getRoleDetail() {
        return "Event: " + assignedEvent;
    }

    @Override
    public String getResponsibilities() {
        return "Plans schedules, coordinates venues, and manages volunteers for " + assignedEvent + ".";
    }

    @Override
    public boolean canApproveBudget() {
        return true;
    }

    @Override
    public double getSpendingLimit() {
        return 5000.0;
    }

    @Override
    public boolean canManageMembers() {
        return false;
    }

    @Override
    public String performDuty() {
        return getName() + " (Event Lead) coordinates logistics and stage schedule for " + assignedEvent + ".";
    }
}
