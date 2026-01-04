package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.interfaces.Payable;

public class Bill implements Payable {
    private Appointment appointment;
    private double totalAmount;

    public Bill(Appointment appointment) {
        this.appointment = appointment;
        // Calculate base cost from the Doctor's fee
        this.totalAmount = appointment.getDoctor().getConsultationFee();
    }

    @Override
    public double getPayableAmount() {
        double tax = totalAmount * Constants.TAX_RATE;
        return totalAmount + tax;
    }

    /**
     * Generates an Immutable BillSummary object.
     */
    public BillSummary generateSummary() {
        double tax = totalAmount * Constants.TAX_RATE;
        double net = totalAmount + tax;

        // Return the immutable record
        return new BillSummary(
                "BILL-" + appointment.getAppointmentId(),
                appointment.getPatient().getName(),
                totalAmount,
                tax,
                net
        );
    }
}