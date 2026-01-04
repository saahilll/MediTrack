package com.airtribe.meditrack.constants;

public class Constants {

    public static final double TAX_RATE = 0.18; // 18% Tax on bills
    public static final String DATA_FILE_PATH = "data/";

    public enum AppointmentStatus {
        PENDING,
        CONFIRMED,
        CANCELLED,
        COMPLETED
    }

    public enum Specialization {
        CARDIOLOGY,
        DERMATOLOGY,
        ORTHOPEDICS,
        GENERAL_PHYSICIAN,
        PEDIATRICS,
        NEUROLOGY
    }
}