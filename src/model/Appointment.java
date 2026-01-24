package model;

import exception.InvalidInputException;

public class Appointment implements Schedulable {
    private int appointmentId;
    private String patientName;
    private Doctor doctor;       // relation to Doctor object
    private String dateTime;     // e.g., "2026-02-10 14:00"
    private String status;       // Scheduled / Cancelled / Completed

    public Appointment(int appointmentId, String patientName, Doctor doctor, String dateTime) throws InvalidInputException {
        setAppointmentId(appointmentId);
        setPatientName(patientName);
        setDoctor(doctor);
        setDateTime(dateTime); // throws custom exception
        this.status = "Scheduled";
    }

    public int getAppointmentId() { return appointmentId; }
    public String getPatientName() { return patientName; }
    public Doctor getDoctor() { return doctor; }
    public String getDateTime() { return dateTime; }
    public String getStatus() { return status; }

    // Setters must throw (Week 6)
    public void setAppointmentId(int appointmentId) {
        if (appointmentId <= 0) throw new IllegalArgumentException("appointmentId must be > 0");
        this.appointmentId = appointmentId;
    }

    public void setPatientName(String patientName) {
        if (patientName == null || patientName.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name cannot be empty");
        }
        this.patientName = patientName.trim();
    }

    public void setDoctor(Doctor doctor) {
        if (doctor == null) throw new IllegalArgumentException("Doctor cannot be null");
        this.doctor = doctor;
    }

    public void setDateTime(String dateTime) throws InvalidInputException {
        if (dateTime == null || dateTime.trim().isEmpty()) {
            throw new InvalidInputException("Date/time cannot be empty");
        }
        // простая проверка формата (не идеальная, но ок для Week 6)
        String dt = dateTime.trim();
        if (!dt.contains("-") || !dt.contains(":")) {
            throw new InvalidInputException("Invalid date/time format. Example: 2026-02-10 14:00");
        }
        this.dateTime = dt;
    }

    // Interface methods
    @Override
    public void reschedule(String newDateTime) throws InvalidInputException {
        if (status.equalsIgnoreCase("Cancelled")) {
            throw new IllegalArgumentException("Cannot reschedule a cancelled appointment.");
        }
        setDateTime(newDateTime);
        status = "Scheduled";
    }

    @Override
    public void cancel() {
        status = "Cancelled";
    }

    public void complete() {
        if (status.equalsIgnoreCase("Cancelled")) {
            throw new IllegalArgumentException("Cannot complete a cancelled appointment.");
        }
        status = "Completed";
    }

    @Override
    public boolean isActive() {
        return status.equalsIgnoreCase("Scheduled");
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id=" + appointmentId +
                ", patient='" + patientName + '\'' +
                ", doctor='" + doctor.getName() + '\'' +
                ", spec='" + doctor.getSpecialization() + '\'' +
                ", dateTime='" + dateTime + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
