// ==============================
// Abstraction.java
// (Abstraction Principle)
// ==============================

abstract class SleepMonitor {
    public abstract void trackSleep(User user, String date, double hours);
    public abstract void evaluateSleepDuration(User user);
    public abstract void applyLockRule(User user);
}
