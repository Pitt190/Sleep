// ==============================
// Inheritance.java
// (Inheritance + Polymorphism)
// ==============================

import java.util.ArrayList;

abstract class User {
    protected String name;
    protected int age;
    protected ArrayList<SleepData> sleepHistory = new ArrayList<>();

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract void displayStatus();

    public int getRecommendedHours() {
        if (age >= 6 && age <= 12) return 9;
        if (age >= 13 && age <= 18) return 8;
        return 8;
    }
}

class RegularUser extends User {
    public RegularUser(String name, int age) {
        super(name, age);
    }

    @Override
    public void displayStatus() {
        System.out.println("\n--- Regular User Status ---");
        System.out.println("Name: " + name);

        if (!sleepHistory.isEmpty()) {
            SleepData last = sleepHistory.get(sleepHistory.size() - 1);
            System.out.println("Last Sleep: " + last.getHoursSlept() + " hrs");
            System.out.println("Locked Tonight? " + (last.isLocked() ? "YES" : "NO"));
        } else {
            System.out.println("No sleep data yet.");
        }
    }
}

class AdminUser extends User {
    public AdminUser(String name, int age) {
        super(name, age);
    }

    @Override
    public void displayStatus() {
        System.out.println("\n--- Admin Status ---");
        System.out.println("Name: " + name);
        System.out.println("Total Logs: " + sleepHistory.size());
    }

    public void overrideLock(SleepData d) {
        d.unlockDevice();
        System.out.println("Admin override: Device unlocked.");
    }

    public void viewAllLogs() {
        System.out.println("\n--- ALL SLEEP LOGS ---");
        for (SleepData s : sleepHistory) {
            System.out.println(s.getDate() + " — " + s.getHoursSlept() +
                    " hrs | Locked: " + s.isLocked());
        }
    }
}
