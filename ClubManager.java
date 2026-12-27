import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ClubManager {
    private static final Scanner scanner = new Scanner(System.in);
    private static int nextId = 106;

    public static void main(String[] args) {
        List<Member> members = seedMembers();
        System.out.println("=== Campus Club Member Manager ===");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    printSummary(members);
                    break;
                case "2":
                    runDuties(members);
                    break;
                case "3":
                    checkExpenseApprovals(members);
                    break;
                case "4":
                    addMember(members);
                    break;
                case "5":
                    searchMembers(members);
                    break;
                case "0":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 0 to 5.");
            }
        }

        scanner.close();
    }

    private static List<Member> seedMembers() {
        List<Member> list = new ArrayList<>();
        list.add(new President("M101", "Aarav Mehta", "CSE", 4, "2026-27"));
        list.add(new Treasurer("M102", "Priya Nair", "ECE", 3, 35000.0));
        list.add(new EventLead("M103", "Rohan Verma", "IT", 3, "TechFest 2026"));
        list.add(new Volunteer("M104", "Sneha Kulkarni", "CSE", 2, 18));
        list.add(new Volunteer("M105", "Kabir Joshi", "ME", 1, 9));
        return list;
    }

    private static void printMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Show all members summary");
        System.out.println("2. Run member duties");
        System.out.println("3. Check who can approve an expense");
        System.out.println("4. Add a new member");
        System.out.println("5. Search members by name or role");
        System.out.println("0. Quit");
        System.out.print("Choose an option: ");
    }

    private static void printSummary(List<Member> members) {
        System.out.println("\n=== Club Members Summary (" + members.size() + " total) ===");
        Map<String, Integer> roleCounts = new LinkedHashMap<>();

        for (Member member : members) {
            System.out.println(member.formatSummary());
            System.out.println("--------------------------------------------------");
            String role = member.getRole();
            roleCounts.put(role, roleCounts.getOrDefault(role, 0) + 1);
        }

        System.out.print("Role breakdown: ");
        List<String> parts = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : roleCounts.entrySet()) {
            parts.add(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println(String.join(" | ", parts));
    }

    private static void runDuties(List<Member> members) {
        System.out.println("\n--- Daily Club Duties ---");
        for (Member member : members) {
            System.out.println("- " + member.performDuty());
        }
    }

    private static void checkExpenseApprovals(List<Member> members) {
        double amount = readPositiveDouble("Enter expense amount (Rs.): ");
        System.out.printf("%nWho can approve Rs. %.0f?%n", amount);
        for (Member member : members) {
            String status = member.approveExpense(amount) ? "APPROVED" : "NOT ALLOWED";
            System.out.printf("- %-16s (%-10s): %s%n", member.getName(), member.getRole(), status);
        }
    }

    private static void addMember(List<Member> members) {
        System.out.println("\nSelect role: 1. President  2. Treasurer  3. Event Lead  4. Volunteer");
        String roleChoice = scanner.nextLine().trim();
        if (!roleChoice.matches("[1-4]")) {
            System.out.println("Invalid role selection.");
            return;
        }

        String id = "M" + nextId++;
        String name = readNonEmpty("Name: ");
        String dept = readNonEmpty("Department: ");
        int year = readIntInRange("Year (1-5): ", 1, 5);

        switch (roleChoice) {
            case "1":
                String term = readNonEmpty("Term (e.g. 2026-27): ");
                members.add(new President(id, name, dept, year, term));
                break;
            case "2":
                double fund = readPositiveDouble("Managed fund (Rs.): ");
                members.add(new Treasurer(id, name, dept, year, fund));
                break;
            case "3":
                String event = readNonEmpty("Assigned event: ");
                members.add(new EventLead(id, name, dept, year, event));
                break;
            case "4":
                int hours = readIntInRange("Hours logged (0-500): ", 0, 500);
                members.add(new Volunteer(id, name, dept, year, hours));
                break;
        }

        System.out.println("Added member " + name + " with ID " + id + ".");
    }

    private static void searchMembers(List<Member> members) {
        String query = readNonEmpty("Search name or role: ").toLowerCase();
        int matches = 0;

        for (Member member : members) {
            if (member.getName().toLowerCase().contains(query)
                    || member.getRole().toLowerCase().contains(query)) {
                System.out.println("\n" + member.formatSummary());
                matches++;
            }
        }

        if (matches == 0) {
            System.out.println("No matching members found.");
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Value cannot be empty.");
        }
    }

    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // fall through to retry message
            }
            System.out.println("Please enter a whole number between " + min + " and " + max + ".");
        }
    }

    private static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // fall through to retry message
            }
            System.out.println("Please enter a positive number.");
        }
    }
}
