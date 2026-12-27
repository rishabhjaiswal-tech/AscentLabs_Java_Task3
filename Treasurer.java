public class Treasurer extends Member {
    private final double managedFund;

    public Treasurer(String id, String name, String department, int year, double managedFund) {
        super(id, name, department, year);
        this.managedFund = Math.max(0.0, managedFund);
    }

    public double getManagedFund() {
        return managedFund;
    }

    @Override
    public String getRole() {
        return "Treasurer";
    }

    @Override
    public String getRoleDetail() {
        return String.format("Managed fund: Rs. %.0f", managedFund);
    }

    @Override
    public String getResponsibilities() {
        return "Tracks club funds, verifies bills/receipts, and prepares budget reports.";
    }

    @Override
    public boolean canApproveBudget() {
        return true;
    }

    @Override
    public double getSpendingLimit() {
        return Math.min(20000.0, managedFund);
    }

    @Override
    public boolean canManageMembers() {
        return false;
    }

    @Override
    public String performDuty() {
        return String.format("%s (Treasurer) reconciles receipts and updates the Rs. %.0f fund ledger.",
                getName(), managedFund);
    }
}
