# JVM Architecture & Internals Report
**Project:** MediTrack - Clinic & Appointment Management System
**Author:** Saahil Pandya

## 1. Overview: "Write Once, Run Anywhere" (WORA)
Java's core philosophy is platform independence. This is achieved through the **Java Virtual Machine (JVM)**.

* **Source Code (.java):** We write code in human-readable Java (e.g., `Main.java`).
* **Compilation:** The `javac` compiler translates this into **Bytecode** (`.class` files), not machine code.
* **Execution:** The JVM acts as a translation layer. It interprets this bytecode into native machine code specific to the operating system (Windows, Linux, macOS) at runtime.
    * *Relevance to MediTrack:* The `MediTrack.jar` file we build can run on any hospital computer, regardless of whether they use Windows or Linux, as long as a JVM is installed.

## 2. The Class Loader Subsystem
When we run `java com.airtribe.meditrack.Main`, the JVM doesn't load every file at once. It uses **Dynamic Class Loading**:

1.  **Loading:** The Class Loader finds the `.class` file (e.g., `Doctor.class`) and reads the binary data into the **Method Area**.
2.  **Linking:**
    * *Verification:* Ensures the bytecode is valid and safe (no buffer overflows).
    * *Preparation:* Allocates memory for static variables (e.g., `Constants.TAX_RATE`) and sets default values.
    * *Resolution:* Replaces symbolic references (like `new Doctor()`) with direct memory references.
3.  **Initialization:** Executes static blocks.
    * *In MediTrack:* This is when the `static {}` block in our `AIHelper` class runs to populate the symptom map.

## 3. Runtime Data Areas
The JVM divides memory into five distinct parts during execution:

### A. Method Area (Shared)
* Stores class structures, method data, and static variables.
* *In MediTrack:* Stores the blueprint of `Doctor`, `Patient`, and the static `symptomMap` from `AIHelper`.

### B. Heap Area (Shared)
* The largest memory area where **Objects** and **Arrays** are stored. Garbage Collection (GC) happens here.
* *In MediTrack:* Every time we call `new Doctor(...)` or `new ArrayList<>()`, that data lives here. If we delete an appointment, the GC eventually frees this space.

### C. Stack Area (Per Thread)
* Stores frames for method calls. Each frame holds local variables and partial results.
* *In MediTrack:* When `Main` calls `appointmentService.bookAppointment()`, a new frame is pushed onto the stack. Variables like `docId` (local string) live here. When the method finishes, the frame is popped (destroyed).

### D. PC Register (Per Thread)
* Program Counter. It holds the address of the *current* instruction being executed.

### E. Native Method Stack
* Used for native methods written in C/C++ (not heavily used in MediTrack, but essential for low-level OS interactions like File I/O).

## 4. Execution Engine
This is the heart of the JVM that executes the bytecode loaded into the Runtime Data Areas.

### A. Interpreter
Reads bytecode line-by-line and converts it to machine code.
* *Pros:* Starts fast.
* *Cons:* Slow execution if the same method is called many times (e.g., a loop searching for doctors).

### B. JIT (Just-In-Time) Compiler
To improve performance, the JIT compiler detects "hotspots" (code that runs frequently).
* It compiles that specific bytecode into native machine code *once* and caches it.
* Next time that method is called, the JVM uses the compiled native code directly, which is much faster.
* *In MediTrack:* If thousands of users search for doctors, the `search()` method becomes a "hotspot," and JIT optimizes it.

### C. Garbage Collector (GC)
Automatically manages memory by removing objects from the **Heap** that are no longer reachable (referenced).
* *In MediTrack:* If we remove a `Doctor` from our `DataStore` list, there are no more references to that object. The GC sees this and reclaims the memory.

## 5. JIT Compiler vs. Interpreter (Comparison)

| Feature | Interpreter | JIT Compiler |
| :--- | :--- | :--- |
| **Execution Mode** | Line-by-line translation. | Compiles blocks of code to native machine code. |
| **Speed** | Slower for repetitive code. | Much faster for repetitive code. |
| **Startup** | Fast (starts immediately). | Slower (needs time to compile). |
| **Role in JVM** | Handles initial execution. | Takes over for "Hotspots" (frequently used methods). |