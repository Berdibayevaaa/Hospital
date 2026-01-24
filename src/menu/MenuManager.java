package menu;

import exception.InvalidInputException;
import model.*;

import java.util.ArrayList;
import java.util.Scanner;

public class MenuManager implements Menu {
    private final Scanner scanner = new Scanner(System.in);

    // Polymorphic list
    private final ArrayList<MedicalStaff> staffList = new ArrayList<>();
    private final ArrayList<Appointment> appointments = new ArrayList<>();

    public MenuManager() {
        seedData();
    }

    @Override
    public void displayMenu() {
        System.out.println("\n========================================");
        System.out.println(" HOSPITAL MANAGEMENT SYSTEM (WEEK 6)");
        System.out.println("========================================");
        System.out.println("1. Add Doctor");
        System.out.println("2. Add Nurse");
        System.out.println("3. View All Staff");
        System.out.println("4. Make All Staff Work (Polymorphism Demo)");
        System.out.println("5. View Doctors Only");
        System.out.println("6. View Nurses Only");
        System.out.println("----------------------------------------");
        System.out.println("7. Create Appointment");
        System.out.println("8. View Appointments");
        System.out.println("9. Cancel Appointment");
        System.out.println("10. Reschedule Appointment");
        System.out.println("11. Complete Appointment");
        System.out.println("----------------------------------------");
        System.out.println("0. Exit");
        System.out.println("========================================");
    }

    @Override
    public void run() {
        boolean running = true;

        while (running) {
            displayMenu();
            System.out.print("Enter choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1 -> addDoctor();
                    case 2 -> addNurse();
                    case 3 -> viewAllStaff();
                    case 4 -> makeAllWork();
                    case 5 -> viewDoctorsOnly();
                    case 6 -> viewNursesOnly();
                    case 7 -> createAppointment();
                    case 8 -> viewAppointments();
                    case 9 -> cancelAppointment();
                    case 10 -> rescheduleAppointment();
                    case 11 -> completeAppointment();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println("Input Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }

        System.out.println("\n=== Program Complete ===");
    }

    // ---------------- STAFF ----------------

    private void addDoctor() {
        System.out.println("\n--- ADD DOCTOR ---");
        int id = readInt("Staff ID: ");
        String name = readLine("Name: ");
        double salary = readDouble("Salary: ");
        int exp = readInt("Experience years: ");
        String spec = readLine("Specialization: ");

        Doctor doctor = new Doctor(id, name, salary, exp, spec);
        staffList.add(doctor);
        System.out.println("✅ Doctor added!");
    }

    private void addNurse() {
        System.out.println("\n--- ADD NURSE ---");
        int id = readInt("Staff ID: ");
        String name = readLine("Name: ");
        double salary = readDouble("Salary: ");
        int exp = readInt("Experience years: ");
        String shift = readLine("Shift (Day/Night): ");

        Nurse nurse = new Nurse(id, name, salary, exp, shift);
        staffList.add(nurse);
        System.out.println("✅ Nurse added!");
    }

    private void viewAllStaff() {
        System.out.println("\n--- ALL STAFF (POLYMORPHIC) ---");
        if (staffList.isEmpty()) {
            System.out.println("No staff found.");
            return;
        }

        for (MedicalStaff s : staffList) {
            System.out.println(s);

            // instanceof + downcasting demo
            if (s instanceof Doctor d) {
                System.out.println("   Surgery allowed: " + d.canPerformSurgery());
            } else if (s instanceof Nurse n) {
                System.out.println("   Night shift: " + n.isNightShift());
            }
        }
    }

    private void makeAllWork() {
        System.out.println("\n--- POLYMORPHISM: work() ---");
        if (staffList.isEmpty()) {
            System.out.println("No staff found.");
            return;
        }
        for (MedicalStaff s : staffList) {
            s.work(); // polymorphism
        }
    }

    private void viewDoctorsOnly() {
        System.out.println("\n--- DOCTORS ONLY ---");
        int count = 0;
        for (MedicalStaff s : staffList) {
            if (s instanceof Doctor d) {
                count++;
                System.out.println(count + ") " + d.getName() + " | " + d.getSpecialization() +
                        " | exp=" + d.getExperienceYears() + " | surgery=" + d.canPerformSurgery());
            }
        }
        if (count == 0) System.out.println("No doctors found.");
    }

    private void viewNursesOnly() {
        System.out.println("\n--- NURSES ONLY ---");
        int count = 0;
        for (MedicalStaff s : staffList) {
            if (s instanceof Nurse n) {
                count++;
                System.out.println(count + ") " + n.getName() + " | shift=" + n.getShift() +
                        " | exp=" + n.getExperienceYears() + " | night=" + n.isNightShift());
            }
        }
        if (count == 0) System.out.println("No nurses found.");
    }

    // ---------------- APPOINTMENTS ----------------

    private void createAppointment() throws InvalidInputException {
        System.out.println("\n--- CREATE APPOINTMENT ---");

        ArrayList<Doctor> doctors = getDoctors();
        if (doctors.isEmpty()) {
            System.out.println("❗ No doctors available. Add a doctor first.");
            return;
        }

        System.out.println("Available doctors:");
        for (Doctor d : doctors) {
            System.out.println(" - ID " + d.getStaffId() + ": " + d.getName() + " (" + d.getSpecialization() + ")");
        }

        int appId = readInt("Appointment ID: ");
        String patientName = readLine("Patient name: ");
        int doctorId = readInt("Doctor ID: ");
        String dateTime = readLine("Date/time (e.g., 2026-02-10 14:00): ");

        Doctor chosenDoctor = findDoctorById(doctorId);
        if (chosenDoctor == null) throw new IllegalArgumentException("Doctor not found: " + doctorId);

        Appointment a = new Appointment(appId, patientName, chosenDoctor, dateTime);
        appointments.add(a);
        System.out.println("✅ Appointment created!");
    }

    private void viewAppointments() {
        System.out.println("\n--- APPOINTMENTS ---");
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        for (Appointment a : appointments) {
            System.out.println(a);
        }
    }

    private void cancelAppointment() {
        System.out.println("\n--- CANCEL APPOINTMENT ---");
        viewAppointments();
        if (appointments.isEmpty()) return;

        int id = readInt("Appointment ID to cancel: ");
        Appointment a = findAppointmentById(id);
        if (a == null) throw new IllegalArgumentException("Appointment not found: " + id);

        a.cancel();
        System.out.println("✅ Cancelled: " + a);
    }

    private void rescheduleAppointment() throws InvalidInputException {
        System.out.println("\n--- RESCHEDULE APPOINTMENT ---");
        viewAppointments();
        if (appointments.isEmpty()) return;

        int id = readInt("Appointment ID to reschedule: ");
        Appointment a = findAppointmentById(id);
        if (a == null) throw new IllegalArgumentException("Appointment not found: " + id);

        String newDT = readLine("New date/time: ");
        a.reschedule(newDT);
        System.out.println("✅ Updated: " + a);
    }

    private void completeAppointment() {
        System.out.println("\n--- COMPLETE APPOINTMENT ---");
        viewAppointments();
        if (appointments.isEmpty()) return;

        int id = readInt("Appointment ID to complete: ");
        Appointment a = findAppointmentById(id);
        if (a == null) throw new IllegalArgumentException("Appointment not found: " + id);

        a.complete();
        System.out.println("✅ Updated: " + a);
    }

    // ---------------- FINDERS ----------------

    private Doctor findDoctorById(int id) {
        for (MedicalStaff s : staffList) {
            if (s instanceof Doctor d && d.getStaffId() == id) return d;
        }
        return null;
    }

    private Appointment findAppointmentById(int id) {
        for (Appointment a : appointments) {
            if (a.getAppointmentId() == id) return a;
        }
        return null;
    }

    private ArrayList<Doctor> getDoctors() {
        ArrayList<Doctor> docs = new ArrayList<>();
        for (MedicalStaff s : staffList) {
            if (s instanceof Doctor d) docs.add(d);
        }
        return docs;
    }

    // ---------------- INPUT HELPERS (with exceptions) ----------------

    private int readInt(String prompt) {
        System.out.print(prompt);
        String s = scanner.nextLine().trim();
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Expected integer, got: " + s);
        }
    }

    private double readDouble(String prompt) {
        System.out.print(prompt);
        String s = scanner.nextLine().trim();
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Expected number, got: " + s);
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        String s = scanner.nextLine();
        if (s == null || s.trim().isEmpty()) throw new IllegalArgumentException("Input cannot be empty");
        return s.trim();
    }

    // ---------------- SEED DATA ----------------

    private void seedData() {
        staffList.add(new Doctor(2001, "Dr. Amina", 700000, 12, "Cardiology"));
        staffList.add(new Doctor(2002, "Dr. Timur", 450000, 4, "Therapy"));
        staffList.add(new Nurse(3001, "Dana", 400000, 4, "Night"));

        Doctor d1 = findDoctorById(2001);
        Doctor d2 = findDoctorById(2002);
        try {
            if (d1 != null) appointments.add(new Appointment(1, "Aruzhan K.", d1, "2026-02-10 14:00"));
            if (d2 != null) appointments.add(new Appointment(2, "Dias T.", d2, "2026-02-11 10:30"));
        } catch (InvalidInputException e) {
            // seed should not break program
            System.out.println("Seed error: " + e.getMessage());
        }
    }
}
