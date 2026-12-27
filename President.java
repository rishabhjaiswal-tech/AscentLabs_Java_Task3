public class President extends Member {
    private final String term;

    public President(String id, String name, String department, int year, String term) {
        super(id, name, department, year);
        this.term = (term == null || term.trim().isEmpty()) ? "2026-27" : term.trim();
    }

    public String getTerm() {
        return term;
    }

    @Override
    public String getRole() {
        return "President";
    }

    @Override
    public String getRoleDetail() {
        return "Term " + term;
    }

    @Override
    public String getResponsibilities() {
        return "Leads club meetings, oversees all teams, and gives final event approvals.";
    }

    @Override
    public boolean canApproveBudget() {
        return true;
    }

    @Override
    public double getSpendingLimit() {
        return 50000.0;
    }

    @Override
    public boolean canManageMembers() {
        return true;
    }

    @Override
    public String performDuty() {
        return getName() + " (President) chairs the weekly meeting and signs off on upcoming events.";
    }
}
