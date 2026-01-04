package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.util.List;

public class PatientService {
    private DataStore<Patient> patientStore = new DataStore<>();

    public void registerPatient(String name, int age, String contact) {
        try {
            Validator.validateName(name);
            Validator.validateAge(age);
            Validator.validateContact(contact);

            String id = IdGenerator.getInstance().generatePatientId();
            Patient newPatient = new Patient(id, name, age, contact);

            patientStore.add(id, newPatient);
            System.out.println("Success: Patient registered with ID: " + id);

        } catch (InvalidDataException e) {
            System.out.println("Error registering patient: " + e.getMessage());
        }
    }

    public List<Patient> getAllPatients() {
        return patientStore.getAll();
    }

    public Patient getPatient(String id) {
        return patientStore.get(id);
    }
}