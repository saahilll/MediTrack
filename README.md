# MediTrack - Clinic Management System 🏥

MediTrack is a robust, Core Java application designed to streamline clinic operations. It focuses on doctor-patient appointments, billing, and intelligent symptom-based doctor recommendations.

## 🚀 Features

*   **Doctor Management:** Add doctors with specific specializations, consultation fees, and contact details.
*   **Patient Registration:** Register new patients with unique IDs.
*   **Appointment Booking:** Seamlessly book appointments between registered patients and doctors.
*   **Billing System:** Generate immutable bill summaries including tax calculations.
*   **AI Symptom Checker (Bonus):** A built-in Keyword-Mapping Inference Engine that suggests specializations based on natural language symptom descriptions.
*   **Data Persistence:** Uses a generic `DataStore` for in-memory management of entities.

## 🛠️ Tech Stack

*   **Language:** Java 17+ (Core Java)
*   **Architecture:** Layered (Entity, Service, Utility, Interface)
*   **Design Patterns:** Singleton, Observer, Factory, Strategy (via Polymorphism)

## 📸 Usage

### 1. Main Menu
The application is console-based. Upon running, you are greeted with a menu:

```text
--- MAIN MENU ---
1. Add New Doctor
2. Register New Patient
3. Book Appointment
4. View All Appointments
5. AI Symptom Checker (Find a Doctor)
6. Generate Bill
7. Exit
```

### 2. AI Recommendation Example
Running option `5`:
> **Input:** "I have bad chest pain"
> **Output:** "AI Prediction: You should see a CARDIOLOGY"

## 🏁 Getting Started

### Prerequisites
*   Java JDK 17 or higher
*   Git

### Installation
1.  Clone the repo:
    ```bash
    git clone https://github.com/yourusername/MediTrack.git
    ```
2.  Navigate to the project folder:
    ```bash
    cd MediTrack
    ```

### Running the App
For detailed instructions on compiling and running, please refer to [docs/Setup_Instructions.md](docs/Setup_Instructions.md).

**Quick Start (Console):**
```bash
javac -d out -sourcepath src/main/java src/main/java/com/airtribe/meditrack/Main.java
java -cp out com.airtribe.meditrack.Main
```

## 📂 Project Structure
```
MediTrack/
├── src/main/java/com/airtribe/meditrack/  # Source code
├── docs/                                  # Documentation
├── out/                                   # Compiled binaries
└── README.md
```

## 👨‍💻 Author
**Saahil Pandya**
