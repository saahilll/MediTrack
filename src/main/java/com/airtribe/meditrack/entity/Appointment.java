package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants.AppointmentStatus;
import java.util.Date;

public class Appointment implements Cloneable {
    private String appointmentId;
    private Doctor doctor;
    private Patient patient;
    private Date date;
    private AppointmentStatus status;

    public Appointment(String appointmentId, Doctor doctor, Patient patient, Date date) {
        this.appointmentId = appointmentId;
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.status = AppointmentStatus.PENDING; // Default status
    }

    // --- Getters and Setters ---
    public String getAppointmentId() { return appointmentId; }

    public Doctor getDoctor() { return doctor; }

    public Patient getPatient() { return patient; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public AppointmentStatus getStatus() { return status; }
    public void setStatus(AppointmentStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Appointment{" +
                "ID='" + appointmentId + '\'' +
                ", Doctor=" + doctor.getName() +
                ", Patient=" + patient.getName() +
                ", Status=" + status +
                '}';
    }

    // BONUS: Deep Copy Implementation
    @Override
    public Appointment clone() {
        try {
            Appointment cloned = (Appointment) super.clone();
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}