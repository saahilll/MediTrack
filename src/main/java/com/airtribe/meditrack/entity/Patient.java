package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.interfaces.Searchable;
import java.util.ArrayList;
import java.util.List;

public class Patient extends Person implements Searchable, Cloneable {
    private List<String> medicalHistory; // List of past ailments

    public Patient(String id, String name, int age, String contactNumber) {
        super(id, name, age, contactNumber);
        this.medicalHistory = new ArrayList<>();
    }

    public void addMedicalHistory(String record) {
        this.medicalHistory.add(record);
    }

    @Override
    public void displayDetails() {
        System.out.println("Patient ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Medical History: " + medicalHistory);
    }

    @Override
    public boolean search(String query) {
        return getName().toLowerCase().contains(query.toLowerCase()) ||
                getId().equalsIgnoreCase(query);
    }

    @Override
    public Patient clone() {
        try {
            Patient cloned = (Patient) super.clone();
            cloned.medicalHistory = new ArrayList<>(this.medicalHistory);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(); // Should never happen
        }
    }

    public List<String> getMedicalHistory() { return medicalHistory; }
}