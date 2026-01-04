package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants.Specialization;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.util.ArrayList;
import java.util.List;

public class DoctorService {
    // Using the Generic DataStore to hold Doctors in memory
    private DataStore<Doctor> doctorStore = new DataStore<>();

    /**
     * Creates and registers a new doctor after validation.
     */
    public void addDoctor(String name, int age, String contact, Specialization specialization, double fee) {
        try {
            // 1. Validate Input
            Validator.validateName(name);
            Validator.validateAge(age);
            Validator.validateContact(contact);

            // 2. Generate Unique ID
            String id = IdGenerator.getInstance().generateDoctorId();

            // 3. Create Object
            Doctor newDoctor = new Doctor(id, name, age, contact, specialization, fee);

            // 4. Save to Store
            doctorStore.add(id, newDoctor);
            System.out.println("Success: Doctor added with ID: " + id);

        } catch (InvalidDataException e) {
            System.out.println("Error adding doctor: " + e.getMessage());
        }
    }

    public List<Doctor> getAllDoctors() {
        return doctorStore.getAll();
    }

    public Doctor getDoctor(String id) {
        return doctorStore.get(id);
    }

    /**
     * Search functionality implementing the Searchable interface logic.
     */
    public List<Doctor> searchDoctors(String query) {
        List<Doctor> results = new ArrayList<>();
        for (Doctor doc : doctorStore.getAll()) {
            if (doc.search(query)) { // Polymorphic call to Doctor.search()
                results.add(doc);
            }
        }
        return results;
    }
}