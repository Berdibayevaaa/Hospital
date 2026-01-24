package model;

public class Doctor extends MedicalStaff {
    private String specialization;

    public Doctor(int staffId, String name, double salary, int experienceYears, String specialization) {
        super(staffId, name, salary, experienceYears);
        setSpecialization(specialization);
    }

    public String getSpecialization() { return specialization; }

    public void setSpecialization(String specialization) {
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Specialization cannot be empty");
        }
        this.specialization = specialization.trim();
    }

    // Required: implement abstract methods
    @Override
    public void work() {
        System.out.println("Doctor " + name + " is examining patients (" + specialization + ").");
    }

    @Override
    public String getRole() {
        return "Doctor";
    }

    // Doctor logic
    public boolean canPerformSurgery() {
        return experienceYears >= 5 && !specialization.equalsIgnoreCase("Intern");
    }

    public void prescribeMedicine(String medicineName) {
        if (medicineName == null || medicineName.trim().isEmpty()) {
            throw new IllegalArgumentException("Medicine name cannot be empty");
        }
        System.out.println("Doctor " + name + " prescribed: " + medicineName.trim());
    }

    @Override
    public String toString() {
        return super.toString() + " | specialization=" + specialization;
    }
}
