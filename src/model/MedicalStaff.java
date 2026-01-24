package model;

public abstract class MedicalStaff {
    // 4+ protected fields
    protected int staffId;
    protected String name;
    protected double salary;
    protected int experienceYears;

    public MedicalStaff(int staffId, String name, double salary, int experienceYears) {
        setStaffId(staffId);
        setName(name);
        setSalary(salary);
        setExperienceYears(experienceYears);
    }

    // Concrete method (allowed in abstract class)
    public void displayInfo() {
        System.out.println(getRole() + ": " + name + " | Salary: " + salary + " KZT");
    }

    // ABSTRACT methods (children MUST implement)
    public abstract void work();
    public abstract String getRole();

    // Getters
    public int getStaffId() { return staffId; }
    public String getName() { return name; }
    public double getSalary() { return salary; }
    public int getExperienceYears() { return experienceYears; }

    // Setters (Week 6: THROW exceptions, no println)
    public void setStaffId(int staffId) {
        if (staffId <= 0) throw new IllegalArgumentException("staffId must be > 0");
        this.staffId = staffId;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty");
        this.name = name.trim();
    }

    public void setSalary(double salary) {
        if (salary < 0) throw new IllegalArgumentException("Salary cannot be negative: " + salary);
        this.salary = salary;
    }

    public void setExperienceYears(int experienceYears) {
        if (experienceYears < 0) throw new IllegalArgumentException("Experience years cannot be negative: " + experienceYears);
        this.experienceYears = experienceYears;
    }

    public boolean isExperienced() {
        return experienceYears >= 5;
    }

    @Override
    public String toString() {
        return "[" + getRole() + "] " + name +
                " (ID=" + staffId +
                ", salary=" + salary +
                ", exp=" + experienceYears + ")";
    }
}
