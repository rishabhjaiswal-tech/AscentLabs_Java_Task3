public class Volunteer extends Member {
    private final int hoursLogged;

    public Volunteer(String id, String name, String department, int year, int hoursLogged) {
        super(id, name, department, year);
        this.hoursLogged = Math.max(0, hoursLogged);
    }

    public int getHoursLogged() {
        return hoursLogged;
    }

    @Override
    public String getRole() {
        return "Volunteer";
    }

    @Override
    public String getRoleDetail() {
        return "Service hours logged: " + hoursLogged;
    }

    @Override
    public String getResponsibilities() {
        return "Assists with event setup, registration desks, and student outreach.";
    }

    @Override
    public boolean canApproveBudget() {
        return false;
    }

    @Override
    public double getSpendingLimit() {
        return 0.0;
    }

    @Override
    public boolean canManageMembers() {
        return false;
    }

    @Override
    public String performDuty() {
        return getName() + " (Volunteer) supports event registration (" + hoursLogged + " hrs logged).";
    }
}
