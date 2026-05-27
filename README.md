# 🎓 Student Admission Portal

A Java Swing desktop application for managing student admissions — register students, approve or reject applications, search records, and track statistics, all through a clean GUI.

---

## 📁 Project Structure

```
StudentAdmissionPortal/
├── data/
│   └── students.txt          # Auto-generated data file (do not edit manually)
├── src/
│   ├── Main.java             # Entry point
│   ├── model/
│   │   └── Student.java      # Student data model
│   ├── service/
│   │   └── AdmissionService.java  # Business logic layer
│   ├── util/
│   │   ├── FileHandler.java  # File read/write (CSV format)
│   │   ├── IdGenerator.java  # Auto-generates student IDs (STU1001, STU1002 ...)
│   │   └── Validator.java    # Input validation (email, phone, age, etc.)
│   └── ui/
│       ├── MainFrame.java         # Main window with sidebar navigation
│       ├── StatsPanel.java        # Dashboard with summary cards
│       ├── RegisterPanel.java     # New student registration form
│       ├── ViewStudentsPanel.java # Scrollable table of all students
│       ├── SearchPanel.java       # Search by ID or name
│       ├── UpdateStatusPanel.java # Change admission status
│       └── DeleteStudentPanel.java# Delete a student record
└── README.md
```

---

## ✨ Features

| Feature | Description |
|---|---|
| **Register Student** | Form with full validation — name, email, phone, course, age, gender, 12th % |
| **View All Students** | Colour-coded table with status highlighting (green / orange / red) |
| **Search** | Find students by ID or by name (partial match supported) |
| **Update Status** | Change admission status to APPROVED, PENDING, or REJECTED |
| **Delete Record** | Permanently remove a student with a confirmation dialog |
| **Dashboard** | Live stat cards showing total, approved, pending, and rejected counts |
| **Auto-save** | Data is saved to `data/students.txt` after every operation |
| **Persistent Storage** | Records reload automatically from file on every startup |

---

## 🛠️ Requirements

- **Java JDK 17 or higher** (tested on JDK 25)
- No external libraries — uses only the Java standard library and Swing (built-in)

---

## 🚀 How to Compile & Run

### Step 1 — Open a terminal and navigate to the `src` folder

```cmd
cd path\to\StudentAdmissionPortal\src
```

### Step 2 — Create the output folder

```cmd
mkdir out
```

### Step 3 — Compile all source files

```cmd
javac -d out model\Student.java util\Validator.java util\IdGenerator.java util\FileHandler.java service\AdmissionService.java ui\StatsPanel.java ui\ViewStudentsPanel.java ui\RegisterPanel.java ui\SearchPanel.java ui\UpdateStatusPanel.java ui\DeleteStudentPanel.java ui\MainFrame.java Main.java
```

> ⚠️ The order matters — compile dependencies before the files that use them.

### Step 4 — Run the application

```cmd
java -cp out Main
```

---

## 🖥️ How to Use

1. **Dashboard** — Opens by default. Shows a live count of all student records by status.
2. **Register** — Fill in the form and click *Register Student*. The ID is auto-generated (e.g. `STU1001`).
3. **View All** — Browse the full list in a sortable, colour-coded table. Click *Refresh* to reload.
4. **Search** — Select *Search by ID* or *Search by Name*, type your query, and press *Search*.
5. **Update Status** — Pick a student from the dropdown, choose the new status, and click *Update Status*.
6. **Delete Record** — Pick a student and click *Delete Record*. A confirmation dialog will appear before deletion.

---

## ✅ Validation Rules

| Field | Rule |
|---|---|
| Name | Letters and spaces only, cannot be empty |
| Email | Must match standard email format (e.g. `user@domain.com`) |
| Phone | 10-digit Indian mobile number starting with 6–9 |
| Age | Between 15 and 35 |
| Percentage | Between 0.0 and 100.0 |
| Email | Must be unique — duplicate emails are rejected |

---

## 💾 Data Storage

Student records are saved to `data/students.txt` in a simple comma-separated format:

```
STU1001,Rahul Sharma,rahul@email.com,9876543210,B.Tech,18,Male,88.5,APPROVED
STU1002,Priya Singh,priya@email.com,9123456780,B.Sc,17,Female,76.0,PENDING
```

The file is created automatically on first registration. Do not edit it manually.

---

## 🎨 UI Overview

```
┌─────────────────────────────────────────────────────┐
│  🎓  Student Admission Portal                        │  ← Header
├───────────────┬─────────────────────────────────────┤
│  📊 Dashboard │                                     │
│  📝 Register  │        Active Panel                 │
│  👥 View All  │        (swaps on click)             │
│  🔍 Search    │                                     │
│  ✅ Update    │                                     │
│  🗑 Delete    │                                     │
└───────────────┴─────────────────────────────────────┘
   Sidebar          Content Area (CardLayout)
```

---

Built as a Java OOP project demonstrating:
- MVC-style layered architecture (model / service / ui / util)
- Java Swing GUI with `CardLayout` navigation
- File-based persistence
- Input validation
- Clean separation of concerns