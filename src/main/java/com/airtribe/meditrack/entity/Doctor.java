package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants.Specialization;
import com.airtribe.meditrack.interfaces.Searchable;

public class Doctor extends Person implements Searchable {
    private Specialization specialization;
    private double consultationFee;

    public Doctor(String id, String name, int age, String contactNumber, Specialization specialization, double consultationFee) {
        super(id, name, age, contactNumber); // Constructor Chaining
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    @Override
    public void displayDetails() {
        System.out.println("Doctor ID: " + getId());
        System.out.println("Name: Dr. " + getName());
        System.out.println("Specialization: " + specialization);
        System.out.println("Fee: $" + consultationFee);
    }

    @Override
    public boolean search(String query) {
        return getName().toLowerCase().contains(query.toLowerCase()) ||
                specialization.toString().toLowerCase().contains(query.toLowerCase());
    }

    public Specialization getSpecialization() { return specialization; }
    public void setSpecialization(Specialization specialization) { this.specialization = specialization; }

    public double getConsultationFee() { return consultationFee; }
    public void setConsultationFee(double consultationFee) { this.consultationFee = consultationFee; }
}