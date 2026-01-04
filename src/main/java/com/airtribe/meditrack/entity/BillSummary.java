package com.airtribe.meditrack.entity;

// Final class prevents inheritance
public final class BillSummary {
    private final String billId;
    private final String patientName;
    private final double totalAmount;
    private final double taxAmount;
    private final double netAmount;

    // Constructor initializes all fields once
    public BillSummary(String billId, String patientName, double totalAmount, double taxAmount, double netAmount) {
        this.billId = billId;
        this.patientName = patientName;
        this.totalAmount = totalAmount;
        this.taxAmount = taxAmount;
        this.netAmount = netAmount;
    }

    // Getters only (No Setters!)
    public String getBillId() { return billId; }
    public String getPatientName() { return patientName; }
    public double getTotalAmount() { return totalAmount; }
    public double getTaxAmount() { return taxAmount; }
    public double getNetAmount() { return netAmount; }

    @Override
    public String toString() {
        return String.format("Bill Summary [ID: %s] | Patient: %s | Net Paid: $%.2f (Inc. Tax: $%.2f)",
                billId, patientName, netAmount, taxAmount);
    }
}