// ==============================
// Encapsulation.java
// (Encapsulation Principle)
// ==============================

public class SleepData {
    private double hoursSlept;
    private String date;
    private boolean isLocked;

    public SleepData(String date, double hoursSlept) {
        this.date = date;
        setHoursSlept(hoursSlept);
        this.isLocked = false;
    }

    public double getHoursSlept() { return hoursSlept; }

    public void setHoursSlept(double hoursSlept) {
        if (hoursSlept < 0 || hoursSlept > 24)
            this.hoursSlept = 0;
        else
            this.hoursSlept = hoursSlept;
    }

    public String getDate() { return date; }

    public boolean isLocked() { return isLocked; }

    public void lockDevice() { this.isLocked = true; }

    public void unlockDevice() { this.isLocked = false; }
}
