# MediTrack Setup Instructions

Welcome to the **MediTrack** Clinic & Appointment Management System. This guide will help you set up, compile, and run the application on your local machine.

## 1. Prerequisites

Before you begin, ensure you have the following installed:

*   **Java Development Kit (JDK):** Version 17 or higher is recommended.
    *   Verify installation by running: `java -version` and `javac -version` in your terminal.
*   **Git:** To clone the repository (if you found this in a repo).

## 2. Project Structure

The project follows a standard Java Core structure:

```
MediTrack/
├── src/
│   └── main/
│       └── java/
│           └── com/airtribe/meditrack/
│               ├── Main.java          # Entry point
│               ├── entity/            # Data models
│               ├── service/           # Business logic
│               ├── util/              # Utilities (AI, ID Generator)
│               └── ...
├── docs/                              # Documentation
├── out/                               # Compiled output (generated)
└── ...
```

## 3. How to Run (Command Line)

### Step 1: Open a Terminal
Navigate to the root directory of the project (where the `src` folder is located).

```powershell
cd path/to/MediTrack
```

### Step 2: Compile the Code
We need to compile the Java source files into bytecode. We will place the compiled files in an `out` directory.

Run the following command:

```powershell
javac -d out -sourcepath src/main/java src/main/java/com/airtribe/meditrack/Main.java
```

*   `-d out`: Specifies the destination directory for compiled `.class` files.
*   `-sourcepath src/main/java`: Tells the compiler where to look for other source files.

### Step 3: Run the Application
Once compiled, you can run the application using the `java` command, pointing to the classpath (`out`) and the fully qualified name of the Main class.

```powershell
java -cp out com.airtribe.meditrack.Main
```

You should see the welcome message:
```text
==========================================
   Welcome to MediTrack Management System
==========================================
```

## 4. How to Run (IntelliJ IDEA)

1.  Open **IntelliJ IDEA**.
2.  Select **Open** and choose the `MediTrack` folder.
3.  Wait for IntelliJ to index the files.
4.  Navigate to `src/main/java/com/airtribe/meditrack/Main.java` in the Project view.
5.  Right-click on `Main.java` and select **Run 'Main.main()'**.
6.  The application will start in the Run console at the bottom.

## 5. Usage Tips

*   **Pre-loaded Data:** The system starts with some dummy data (Dr. House, Dr. Strange) so you can test features like "Book Appointment" immediately without adding doctors first.
*   **AI Feature:** Select Option 5 from the menu to try the Keyword-Based Symptom Checker.

---
**Troubleshooting:**
*   If you get verified `java.lang.NoClassDefFoundError`, ensure you are running the `java` command from the project root and that the `-cp out` flag is correct.
*   If `javac` is not recognized, add your JDK `bin` folder to your system PATH environment variable.
