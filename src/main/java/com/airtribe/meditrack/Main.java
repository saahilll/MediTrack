package com.airtribe.meditrack;

import com.airtribe.meditrack.constants.Constants.Specialization;
import com.airtribe.meditrack.constants.Constants.AppointmentStatus;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.BillSummary;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.util.AIHelper;

import java.util.List;
import java.util.Scanner;

public class Main {

    // Initialize Services (Stateless Singletons for the context of Main)
    private static final DoctorService doctorService = new DoctorService();
    private static final PatientService patientService = new PatientService();
    // Dependency Injection: AppointmentService needs access to Doctor/Patient services
    private static final AppointmentService appointmentService = new AppointmentService(doctorService, patientService);

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   Welcome to MediTrack Management System");
        System.out.println("==========================================");

        // Pre-populate some data for testing (Optional, but helps you test faster)
        seedData();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput();

            try {
                switch (choice) {
                    case 1 -> handleAddDoctor();
                    case 2 -> handleRegisterPatient();
                    case 3 -> handleBookAppointment();
                    case 4 -> handleViewAppointments();
                    case 5 -> handleAIRecommendation(); // BONUS FEATURE
                    case 6 -> handleGenerateBill();
                    case 7 -> {
                        System.out.println("Exiting System. Goodbye!");
                        running = false;
                    }
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Add New Doctor");
        System.out.println("2. Register New Patient");
        System.out.println("3. Book Appointment");
        System.out.println("4. View All Appointments");
        System.out.println("5. AI Symptom Checker (Find a Doctor)");
        System.out.println("6. Generate Bill");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    // --- CASE HANDLERS ---

    private static void handleAddDoctor() {
        System.out.print("Enter Doctor Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = getIntInput();

        System.out.print("Enter Contact: ");
        String contact = scanner.nextLine();

        System.out.println("Select Specialization:");
        for (Specialization s : Specialization.values()) {
            System.out.println("- " + s);
        }
        System.out.print("Enter Specialization (exact match): ");
        String specStr = scanner.nextLine().toUpperCase();
        Specialization spec = Specialization.valueOf(specStr);

        System.out.print("Enter Consultation Fee: ");
        double fee = Double.parseDouble(scanner.nextLine());

        doctorService.addDoctor(name, age, contact, spec, fee);
    }

    private static void handleRegisterPatient() {
        System.out.print("Enter Patient Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = getIntInput();

        System.out.print("Enter Contact: ");
        String contact = scanner.nextLine();

        patientService.registerPatient(name, age, contact);
    }

    private static void handleBookAppointment() {
        System.out.print("Enter Doctor ID: ");
        String docId = scanner.nextLine();

        System.out.print("Enter Patient ID: ");
        String patId = scanner.nextLine();

        try {
            appointmentService.bookAppointment(docId, patId);
            // Success message is handled by the Observer notification in Service
        } catch (Exception e) {
            System.out.println("Booking Failed: " + e.getMessage());
        }
    }

    private static void handleViewAppointments() {
        List<Appointment> list = appointmentService.getAllAppointments();
        if (list.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            for (Appointment a : list) {
                System.out.println(a);
            }
        }
    }

    // --- THE AI BONUS FEATURE ---
    private static void handleAIRecommendation() {
        System.out.println("\n--- AI SYMPTOM CHECKER ---");
        System.out.print("Describe your symptoms (e.g., 'I have bad chest pain'): ");
        String symptoms = scanner.nextLine();

        // 1. Use AIHelper to predict specialization
        Specialization recommendedSpec = AIHelper.predictSpecialization(symptoms);
        System.out.println("AI Prediction: You should see a " + recommendedSpec);

        // 2. Auto-search for doctors with that specialization
        System.out.println("Searching for available doctors...");
        List<Doctor> matches = doctorService.searchDoctors(recommendedSpec.toString());

        if (matches.isEmpty()) {
            System.out.println("No doctors found for this specialization.");
        } else {
            System.out.println("Recommended Doctors:");
            for (Doctor d : matches) {
                d.displayDetails(); // Polymorphic call
                System.out.println("----------------");
            }
        }
    }

    private static void handleGenerateBill() {
        System.out.print("Enter Appointment ID to Bill: ");
        String aptId = scanner.nextLine();

        try {
            BillSummary summary = appointmentService.generateBill(aptId);
            System.out.println("\n$$$ BILL GENERATED $$$");
            System.out.println(summary); // Uses toString() of Immutable class

            // Auto-complete the appointment after billing
            appointmentService.updateAppointmentStatus(aptId, AppointmentStatus.COMPLETED);

        } catch (Exception e) {
            System.out.println("Billing Error: " + e.getMessage());
        }
    }

    // --- HELPER METHODS ---

    private static int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Invalid
        }
    }

    private static void seedData() {
        // Adds dummy data so you don't have to type everything every time you run
        doctorService.addDoctor("Gregory House", 45, "555-0199", Specialization.GENERAL_PHYSICIAN, 150.0); // Corrected Enum case to match
        doctorService.addDoctor("Strange", 42, "555-0100", Specialization.NEUROLOGY, 300.0);
        patientService.registerPatient("John Doe", 30, "555-1234");
    }
}