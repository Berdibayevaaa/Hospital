package model;

public class Nurse extends MedicalStaff {
    private String shift; // Day / Night

    public Nurse(int staffId, String name, double salary, int experienceYears, String shift) {
        super(staffId, name, salary, experienceYears);
        setShift(shift);
    }

    public String getShift() { return shift; }

    public void setShift(String shift) {
        if (shift == null || shift.trim().isEmpty()) {
            throw new IllegalArgumentException("Shift cannot be empty");
        }
        this.shift = shift.trim();
    }

    // Required: implement abstract methods
    @Override
    public void work() {
        System.out.println("Nurse " + name + " is assisting patients during " + shift + " shift.");
    }

    @Override
    public String getRole() {
        return "Nurse";
    }

    // Nurse logic
    public boolean isNightShift() {
        return shift.equalsIgnoreCase("Night");
    }

    public void takeVitals() {
        System.out.println("Nurse " + name + " is taking vitals (BP, pulse, temperature).");
    }

    @Override
    public String toString() {
        return super.toString() + " | shift=" + shift;
    }
}
