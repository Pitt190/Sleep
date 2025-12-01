// ==============================
// main.java
// (Main Program)
// ==============================

import java.util.Scanner;

public class main {   // <-- FIXED: class name must be capitalized and match filename
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SleepTracker tracker = new SleepTracker();

        System.out.println("=== SLEEP MONITORING ===");

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();

        User user;

        System.out.print("Are you an admin? (yes/no): ");
        String isAdmin = sc.nextLine();

        if (isAdmin.equalsIgnoreCase("yes")) {
            System.out.print("Enter admin password: ");
            String password = sc.nextLine();

            if (password.equals("Guidance")) {
                user = new AdminUser(name, age);
                System.out.println("Admin access granted.");
            } else {
                System.out.println("Incorrect password. Proceeding as Regular User.");
                user = new RegularUser(name, age);
            }
        } else {
            user = new RegularUser(name, age);
        }

        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Enter sleep time (hh:mm AM/PM): ");
        String sleepTime = sc.nextLine().toUpperCase();

        System.out.print("Enter wake-up time (hh:mm AM/PM): ");
        String wakeTime = sc.nextLine().toUpperCase();

        double hoursSlept = tracker.calculateSleepHours(sleepTime, wakeTime);

        tracker.trackSleep(user, date, hoursSlept);
        tracker.evaluateSleepDuration(user);
        tracker.applyLockRule(user);

        user.displayStatus();

        if (user instanceof AdminUser) {
            AdminUser admin = (AdminUser) user;

            System.out.print("\nOverride lock? (yes/no): ");
            if (sc.nextLine().equalsIgnoreCase("yes")) {
                SleepData last = user.sleepHistory.get(user.sleepHistory.size() - 1);
                admin.overrideLock(last);
            }

            System.out.print("View all logs? (yes/no): ");
            if (sc.nextLine().equalsIgnoreCase("yes")) {
                admin.viewAllLogs();
            }
        }

        System.out.println("\nProgram ended.");
        sc.close();
    }
}
