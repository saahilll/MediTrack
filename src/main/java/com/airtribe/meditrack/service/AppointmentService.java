package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants.AppointmentStatus;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.BillSummary;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;

import java.util.Date;
import java.util.List;

public class AppointmentService {
    private DataStore<Appointment> appointmentStore = new DataStore<>();

    // Dependencies needed to verify Doctor and Patient exist
    private DoctorService doctorService;
    private PatientService patientService;

    // Constructor Injection
    public AppointmentService(DoctorService doctorService, PatientService patientService) {
        this.doctorService = doctorService;
        this.patientService = patientService;
    }

    /**
     * CORE LOGIC: Books an appointment linking a Doctor and Patient.
     */
    public Appointment bookAppointment(String doctorId, String patientId) throws InvalidDataException {
        // 1. Verify existence
        Doctor doctor = doctorService.getDoctor(doctorId);
        Patient patient = patientService.getPatient(patientId);

        if (doctor == null) {
            throw new InvalidDataException("Doctor not found with ID: " + doctorId);
        }
        if (patient == null) {
            throw new InvalidDataException("Patient not found with ID: " + patientId);
        }

        // 2. Create Appointment
        String aptId = IdGenerator.getInstance().generateAppointmentId();
        Appointment appointment = new Appointment(aptId, doctor, patient, new Date());

        // 3. Save to memory
        appointmentStore.add(aptId, appointment);

        // 4. OBSERVER PATTERN: Notify system
        notifyObservers(appointment, "BOOKED");

        return appointment;
    }

    /**
     * Changes status of appointment (Cancel/Complete).
     */
    public void updateAppointmentStatus(String appointmentId, AppointmentStatus status) throws AppointmentNotFoundException {
        Appointment apt = appointmentStore.get(appointmentId);
        if (apt == null) {
            throw new AppointmentNotFoundException("Appointment ID not found: " + appointmentId);
        }

        apt.setStatus(status);
        notifyObservers(apt, status.toString());
    }

    /**
     * Generates a Bill for a completed appointment.
     */
    public BillSummary generateBill(String appointmentId) throws AppointmentNotFoundException, InvalidDataException {
        Appointment apt = appointmentStore.get(appointmentId);
        if (apt == null) {
            throw new AppointmentNotFoundException("Cannot generate bill. Appointment not found.");
        }

        // Business Rule: Can only bill if confirmed or completed
        if (apt.getStatus() == AppointmentStatus.CANCELLED) {
            throw new InvalidDataException("Cannot generate bill for a Cancelled appointment.");
        }

        Bill bill = new Bill(apt);
        return bill.generateSummary();
    }

    public Appointment getAppointment(String id) {
        return appointmentStore.get(id);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentStore.getAll();
    }

    // --- Observer Pattern Logic ---
    private void notifyObservers(Appointment apt, String action) {
        // In a real system, this would send an email.
        // Here, we print to the console as per requirements.
        System.out.println("\n[NOTIFICATION] >>> Appointment " + action);
        System.out.println("   ID: " + apt.getAppointmentId());
        System.out.println("   Patient: " + apt.getPatient().getName());
        System.out.println("   Doctor: Dr. " + apt.getDoctor().getName());
        System.out.println("   Time: " + apt.getDate());
        System.out.println("------------------------------------------------");
    }
}