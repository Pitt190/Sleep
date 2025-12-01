// ==============================
// SleepTracker.java
// (Implements Abstraction)
// ==============================

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SleepTracker extends SleepMonitor {

    @Override
    public void trackSleep(User user, String date, double hours) {
        SleepData data = new SleepData(date, hours);
        user.sleepHistory.add(data);
    }

    @Override
    public void evaluateSleepDuration(User user) {
        SleepData last = user.sleepHistory.get(user.sleepHistory.size() - 1);
        int needed = user.getRecommendedHours();

        System.out.println("\nRecommended: " + needed + " hrs");
        System.out.println("You Slept: " + last.getHoursSlept() + " hrs");

        if (last.getHoursSlept() < needed) {
            System.out.println("Not enough sleep — device LOCKED.");
            last.lockDevice();
        } else {
            last.unlockDevice();
        }
    }

    @Override
    public void applyLockRule(User user) {
        SleepData last = user.sleepHistory.get(user.sleepHistory.size() - 1);
        if (last.isLocked())
            System.out.println("🔒 Device Locked Tonight");
        else
            System.out.println("🔓 Device Unlocked");
    }

    public double calculateSleepHours(String sleepTime, String wakeTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");

        LocalTime sleep = LocalTime.parse(sleepTime, formatter);
        LocalTime wake = LocalTime.parse(wakeTime, formatter);

        double hours;

        if (wake.isBefore(sleep)) {
            hours = (24 - sleep.getHour() + wake.getHour()) +
                    (wake.getMinute() - sleep.getMinute()) / 60.0;
        } else {
            hours = (wake.getHour() - sleep.getHour()) +
                    (wake.getMinute() - sleep.getMinute()) / 60.0;
        }

        if (hours < 0) hours += 24;

        return hours;
    }
}
