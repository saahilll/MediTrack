package com.airtribe.meditrack.interfaces;

public interface Payable {
    /**
     * Calculates the final amount to be paid.
     * @return double amount
     */
    double getPayableAmount();
}