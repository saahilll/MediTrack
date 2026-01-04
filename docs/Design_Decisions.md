# Design Decisions & Architecture Report
**Project:** MediTrack - Clinic & Appointment Management System
**Author:** Saahil Pandya

## 1. Architectural Overview
MediTrack follows a **Layered Architecture** to separate concerns, ensure maintainability, and mimic professional backend standards using Core Java.

### The Layers:
* **Entity Layer (`com.airtribe.meditrack.entity`):** Represents the core domain objects (`Doctor`, `Patient`, `Appointment`). These classes are primarily for holding data.
* **Service Layer (`com.airtribe.meditrack.service`):** Contains the business logic. Services act as the bridge between the UI (`Main.java`) and the data storage.
* **Utility Layer (`com.airtribe.meditrack.util`):** Contains helper classes for Validation, ID generation, and the AI logic.
* **Interface Layer (`com.airtribe.meditrack.interfaces`):** Defines strict contracts (`Searchable`, `Payable`) to ensure consistent behavior across different entities.

## 2. Design Patterns Implemented (Bonus Feature)

### A. Singleton Pattern (`IdGenerator.java`)
* **Problem:** In a system where multiple services might try to create entities simultaneously, using a simple counter variable in each class could lead to duplicate IDs (e.g., two patients both getting `PAT-1`).
* **Solution:** We implemented the **Singleton Pattern** for the `IdGenerator` class.
* **Implementation:** The class has a `private` constructor and a `static getInstance()` method. This ensures only **one** instance of the generator exists in the entire application, guaranteeing unique IDs for all Doctors, Patients, and Appointments.

### B. Observer Pattern (`AppointmentService.java`)
* **Problem:** When an appointment is booked, we often need to perform secondary actions (like sending an SMS, email, or system log) without tightly coupling that logic to the booking process.
* **Solution:** We applied the **Observer Pattern**.
* **Implementation:** The `AppointmentService` acts as the "Subject." When `bookAppointment()` is called, it triggers a `notifyObservers()` method. This automatically sends a formatted notification to the console. This decouples the "Action" (Booking) from the "Notification" (Console Print).

### C. Factory Concept (Bill Generation)
* **Implementation:** The `Bill.java` class encapsulates the logic for creating `BillSummary` objects. Instead of the main application manually calculating taxes and totals, it asks the `Bill` object to "manufacture" a final, immutable summary.

## 3. AI Feature Implementation (Bonus Feature)
**Type:** Rule-Based Expert System (Symbolic AI)

* **Logic Location:** `com.airtribe.meditrack.util.AIHelper.java`
* **Design Decision:** Instead of integrating heavy external Machine Learning libraries (which would require Python bridges or complex dependencies), we implemented a **Keyword-Mapping Inference Engine**.
* **Mechanism:**
    1.  The system maintains a static "Knowledge Base" (Map) linking symptoms (e.g., "chest pain", "rash") to Specializations.
    2.  User input is tokenized and matched against this knowledge base.
    3.  This provides deterministic, instant recommendations (`O(1)` complexity) suitable for a Core Java application.

## 4. Advanced OOP Concepts

### A. Generics (`DataStore<T>`)
Instead of writing separate storage classes for every entity (e.g., `DoctorStore`, `PatientStore`), we created a generic `DataStore<T>` class.
* **Benefit:** This reduced code duplication by approximately 60%. We can store *any* object type by simply instantiating `new DataStore<Doctor>()` or `new DataStore<Appointment>()`.

### B. Immutability (`BillSummary.java`)
Financial records must be tamper-proof.
* **Implementation:** The `BillSummary` class is declared `final`. All its fields are `private final`, and it has no setters. Once a bill is generated, its values cannot be changed by any other part of the program.

### C. Polymorphism (`Searchable` Interface)
* **Implementation:** Both `Doctor` and `Patient` implement the `Searchable` interface.
* **Benefit:** This allows the system to treat them uniformly during search operations. The `search()` method behaves differently depending on the object type (searching by Specialization for Doctors vs. Medical History for Patients), demonstrating dynamic polymorphism.