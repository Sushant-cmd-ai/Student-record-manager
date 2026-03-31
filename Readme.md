# Student Record Manager
### Java GUI Project | VityArthi — Programming in Java

## About This Project

This is a simple Java desktop application built using **Java Swing** for the graphical user interface (GUI). It was created as part of the *Programming in Java* course on **VityArthi** to practice core Java concepts such as classes, objects, ArrayLists, and event-driven programming.

The application lets users **add**, **view**, and **delete** student records through a clean and straightforward GUI window.

## Features

-  **Add Student** — Enter an ID (numbers only) and a name to register a student
-  **View All Students** — Display the full list of currently added students
-  **Delete Student** — Remove a student record using their ID
-  **Graphical Interface** — Built with Java Swing; no command-line interaction needed


## Requirements & Environment Setup

Before running this project, make sure your system has the following:

### ✅ 1. Install Java JDK (Version 8 or above)

Download from the official site:
-  https://www.oracle.com/java/technologies/downloads/

Or install OpenJDK:
- https://adoptium.net/

After installing, **verify** by opening a terminal and running:

```bash
java -version
javac -version
```

You should see output like:
```
java version "17.0.x" ...
javac 17.0.x
```

> If these commands are not recognized, Java is not installed or not added to your system PATH. Refer to the installation guide for your OS.

###  2. A Terminal or Command Prompt

- **Windows**: Command Prompt (`cmd`) or PowerShell
- **macOS/Linux**: Terminal

### 3. (Optional) Code Editor

You can use any text editor or IDE:
- [VS Code](https://code.visualstudio.com/) — recommended (lightweight)
- [IntelliJ IDEA](https://www.jetbrains.com/idea/)
- [Eclipse](https://www.eclipse.org/)

> No additional libraries or frameworks are required. This project uses only the **Java Standard Library**.



## Project Structure

student_record_manager/
│
├── bin/                        ← compiled .class files go here
├── src/
│   └── main/
│       └── java/
│           ├── Main.java
│           ├── Student.java
│           └── StudentManager.java
│
└── Readme.md

### File Descriptions

| File | Purpose |
|---|---|
| `Main.java` | Sets up the Swing GUI window with input fields, buttons, and output area. Handles all button click events. |
| `Student.java` | A simple class with `id` (int) and `name` (String) fields. Represents a single student record. |
| `StudentManager.java` | Uses an `ArrayList<Student>` to store records. Provides `addStudent`, `deleteStudent`, and `getStudents` methods. |



## How to Run the Project

Follow these steps exactly — no prior knowledge of the project is assumed.

### Step 1 — Download / Clone the Project

Make sure all three `.java` files are saved inside the following folder path:

```
student_record_manager/src/main/java/
```

### Step 2 — Open a Terminal

- **Windows**: Press `Win + R`, type `cmd`, press Enter
- **macOS**: Press `Cmd + Space`, type `Terminal`, press Enter
- **Linux**: Open your terminal application

### Step 3 — Compile the Java Files
```powershell
javac -d bin src\main\java\*.java
```

### Step 4 — Run the Program
```powershell
java -cp bin main.Main
```

> A GUI window titled **"Student Record Manager"** will open.

## How to Use the Application

Once the window opens:

| Step | Action |
|---|---|
| 1 | Click the **ID field** and type a numeric ID (e.g., `101`) |
| 2 | Click the **Name field** and type the student's name (e.g., `Ravi Kumar`) |
| 3 | Click **Add** to save the student record |
| 4 | Click **View** to see all saved students listed in the output area |
| 5 | Enter an existing student's **ID** and click **Delete** to remove them |

**Input Rules:**
- ID must be **numbers only** (e.g., `101`, `202`)
- Name must **not be empty**
- Error messages will appear in the output box for invalid inputs


## Notes

- This is a **beginner-level project** made purely for learning purposes
- **Data is NOT saved permanently** — all records are lost when the program is closed (in-memory only using `ArrayList`)
- No external dependencies or build tools (Maven/Gradle) are required


## What I Learned

- Building desktop GUIs with **Java Swing**
- Using **`JFrame`, `JTextField`, `JButton`, `JTextArea`** components
- Handling **user input and events** with `ActionListener` and `FocusListener`
- Working with **`ArrayList`** to store and manage objects
- Writing **modular, class-based Java code** (separating concerns across `Student`, `StudentManager`, and `Main`)
- Basic **placeholder text** simulation using `FocusAdapter`


## Author

**Course**: Programming in Java — [VityArthi](https://vityarthi.com/)  
**Project**: Student Record Manager  
**Language**: Java (JDK 8+)  
**GUI Library**: Java Swing (built-in)