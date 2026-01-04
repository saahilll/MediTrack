package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * SINGLETON PATTERN implementation.
 * Ensures only one instance of IdGenerator exists to manage unique IDs.
 */
public class IdGenerator {
    // 1. Private static instance
    private static IdGenerator instance;

    // Thread-safe counters
    private AtomicInteger doctorCount = new AtomicInteger(100);
    private AtomicInteger patientCount = new AtomicInteger(1000);
    private AtomicInteger appointmentCount = new AtomicInteger(5000);

    // 2. Private constructor prevents instantiation from outside
    private IdGenerator() {}

    // 3. Public static method to get the single instance
    public static synchronized IdGenerator getInstance() {
        if (instance == null) {
            instance = new IdGenerator();
        }
        return instance;
    }

    public String generateDoctorId() {
        return "DOC-" + doctorCount.getAndIncrement();
    }

    public String generatePatientId() {
        return "PAT-" + patientCount.getAndIncrement();
    }

    public String generateAppointmentId() {
        return "APT-" + appointmentCount.getAndIncrement();
    }
}