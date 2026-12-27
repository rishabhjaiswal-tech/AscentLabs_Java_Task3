public abstract class Member {
    private final String id;
    private final String name;
    private final String department;
    private final int year;

    public Member(String id, String name, String department, int year) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (year < 1 || year > 5) {
            throw new IllegalArgumentException("Year must be between 1 and 5.");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.department = (department == null || department.trim().isEmpty()) ? "General" : department.trim();
        this.year = year;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getYear() {
        return year;
    }

    public abstract String getRole();

    public abstract String getResponsibilities();

    public abstract boolean canApproveBudget();

    public abstract double getSpendingLimit();

    public abstract boolean canManageMembers();

    public abstract String performDuty();

    public boolean approveExpense(double amount) {
        return canApproveBudget() && amount > 0 && amount <= getSpendingLimit();
    }

    public String getRoleDetail() {
        return "-";
    }

    public String formatSummary() {
        String budgetText = canApproveBudget()
                ? String.format("Yes (up to Rs. %.0f)", getSpendingLimit())
                : "No";
        return String.format(
                "[%s] %s | Role: %s | Dept: %s (Year %d)%n"
                        + "   Details          : %s%n"
                        + "   Responsibilities : %s%n"
                        + "   Budget Approval  : %s | Manage Members: %s",
                id, name, getRole(), department, year,
                getRoleDetail(),
                getResponsibilities(),
                budgetText,
                canManageMembers() ? "Yes" : "No"
        );
    }
}
