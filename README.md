# AscentLabs_Java_Task3 - Campus Club Member Manager

A Java OOP console application for managing college club members using inheritance, polymorphism, and encapsulation.

## What It Does
- Defines an abstract base class **`Member`** with encapsulated `private` fields, validation, getters, and polymorphic methods (`getRole()`, `getResponsibilities()`, `canApproveBudget()`, `getSpendingLimit()`, `canManageMembers()`, `performDuty()`).
- Implements **4 specialized subclasses** with genuinely different behaviors and permissions:
  - **`President`** — approves budgets up to Rs. 50,000, can manage members, tracks term.
  - **`Treasurer`** — approves budgets up to Rs. 20,000 (capped by managed fund), tracks club ledger.
  - **`EventLead`** — approves small event budgets up to Rs. 5,000, manages assigned event.
  - **`Volunteer`** — no budget/member permissions, logs service hours.
- Stores all members in a single `List<Member>` and handles every operation through the base type with **zero `instanceof` chains**.
- Provides an interactive menu to view a formatted summary (with role breakdown), run daily duties, check expense approvals, add new members, and search by name or role.

## How to Run
1. Make sure Java (JDK) is installed (`java -version`).
2. Compile all Java files:
   ```bash
   javac *.java
   ```
3. Run the program:
   ```bash
   java ClubManager
   ```

## Sample Run
```text
=== Campus Club Member Manager ===

--- Menu ---
1. Show all members summary
2. Run member duties
3. Check who can approve an expense
4. Add a new member
5. Search members by name or role
0. Quit
Choose an option: 1

=== Club Members Summary (5 total) ===
[M101] Aarav Mehta | Role: President | Dept: CSE (Year 4)
   Details          : Term 2026-27
   Responsibilities : Leads club meetings, oversees all teams, and gives final event approvals.
   Budget Approval  : Yes (up to Rs. 50000) | Manage Members: Yes
--------------------------------------------------
[M102] Priya Nair | Role: Treasurer | Dept: ECE (Year 3)
   Details          : Managed fund: Rs. 35000
   Responsibilities : Tracks club funds, verifies bills/receipts, and prepares budget reports.
   Budget Approval  : Yes (up to Rs. 20000) | Manage Members: No
--------------------------------------------------
[M103] Rohan Verma | Role: Event Lead | Dept: IT (Year 3)
   Details          : Event: TechFest 2026
   Responsibilities : Plans schedules, coordinates venues, and manages volunteers for TechFest 2026.
   Budget Approval  : Yes (up to Rs. 5000) | Manage Members: No
--------------------------------------------------
[M104] Sneha Kulkarni | Role: Volunteer | Dept: CSE (Year 2)
   Details          : Service hours logged: 18
   Responsibilities : Assists with event setup, registration desks, and student outreach.
   Budget Approval  : No | Manage Members: No
--------------------------------------------------
[M105] Kabir Joshi | Role: Volunteer | Dept: ME (Year 1)
   Details          : Service hours logged: 9
   Responsibilities : Assists with event setup, registration desks, and student outreach.
   Budget Approval  : No | Manage Members: No
--------------------------------------------------
Role breakdown: President: 1 | Treasurer: 1 | Event Lead: 1 | Volunteer: 2

--- Menu ---
1. Show all members summary
2. Run member duties
3. Check who can approve an expense
4. Add a new member
5. Search members by name or role
0. Quit
Choose an option: 2

--- Daily Club Duties ---
- Aarav Mehta (President) chairs the weekly meeting and signs off on upcoming events.
- Priya Nair (Treasurer) reconciles receipts and updates the Rs. 35000 fund ledger.
- Rohan Verma (Event Lead) coordinates logistics and stage schedule for TechFest 2026.
- Sneha Kulkarni (Volunteer) supports event registration (18 hrs logged).
- Kabir Joshi (Volunteer) supports event registration (9 hrs logged).

--- Menu ---
1. Show all members summary
2. Run member duties
3. Check who can approve an expense
4. Add a new member
5. Search members by name or role
0. Quit
Choose an option: 3
Enter expense amount (Rs.): 2000

Who can approve Rs. 2000?
- Aarav Mehta      (President ): APPROVED
- Priya Nair       (Treasurer ): APPROVED
- Rohan Verma      (Event Lead): APPROVED
- Sneha Kulkarni   (Volunteer ): NOT ALLOWED
- Kabir Joshi      (Volunteer ): NOT ALLOWED

--- Menu ---
1. Show all members summary
2. Run member duties
3. Check who can approve an expense
4. Add a new member
5. Search members by name or role
0. Quit
Choose an option: 0
Goodbye!
```

## Reflection
I built a Campus Club Member Manager in Java using an abstract `Member` base class and four subclasses (`President`, `Treasurer`, `EventLead`, `Volunteer`). Every field is `private` with getters, and all members live in a single `List<Member>` so the summary, duty runner, and expense-approval checker work purely through overridden methods without any `instanceof` checks.

A key design lesson was making permissions and behavior live inside each subclass rather than writing `if-else` checks in `ClubManager` — for example, `Treasurer` automatically caps its approval limit at `managedFund`, and adding `EventLead` worked without changing any summary or approval logic. For extras, I added an interactive menu for adding new members, searching by name/role, checking expense approvals, and printing a role breakdown. Next, I would save and load the member list from a CSV or JSON file.
