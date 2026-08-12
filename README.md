# Human Resources System

A desktop application for managing company departments, employees, and payroll — built as a course project for **Computer Programming 2 (IT7008)**.

The system provides a simple Java Swing GUI for maintaining department and employee records, assigning staff to departments, designating department heads, and generating fortnightly payroll reports.

## Features

- **Department Management**
  - Add, view, and update department details
  - Delete departments
  - Designate an employee as department head
- **Employee Management**
  - Add, view, and update employee details
  - Delete employees
  - Assign employees to a department
- **Payroll**
  - Generate a payroll report (`payroll.txt`) showing each employee's fortnightly pay and department/company totals
- **Data Persistence**
  - Department and employee data is loaded from and saved to `startup.txt` so information persists between runs

## Tech Stack

- **Language:** Java (JDK 8+)
- **GUI:** Java Swing (built with the NetBeans GUI Builder)
- **Build tool:** Apache Ant (`build.xml`, NetBeans project)
- **IDE:** NetBeans (recommended)

## Project Structure

```
HR-System/
├── src/
│   ├── GUI/            # Swing forms and screens (JFrame classes + .form files)
│   └── Logic/           # Core business logic and data models
│       ├── MainSystem.java      # Loads/saves data, manages departments & employees
│       ├── Employee.java        # Employee model
│       ├── Department.java      # Department model
│       ├── Person.java          # Base class
│       └── *Exception.java      # Custom exceptions for validation and error handling
├── build/               # Compiled classes (generated)
├── dist/                # Packaged JAR output (generated)
├── nbproject/           # NetBeans project configuration
├── build.xml            # Ant build script
├── startup.txt          # Initial/persisted department & employee data
├── payroll.txt          # Generated payroll report output
└── manifest.mf           # JAR manifest
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or later
- NetBeans IDE (recommended) or Apache Ant installed on your `PATH`

### Running with NetBeans

1. Open NetBeans and select **File > Open Project**.
2. Choose the `HR-System` folder.
3. Click **Run Project** (or press `F6`).

### Running with Ant (command line)

```bash
ant build
ant run
```

### Running the JAR directly

```bash
ant jar
java -jar dist/HR-System.jar
```

## Usage

1. Launch the application — the **Human Resources System** main menu appears.
2. Choose **Department** to add, view, update, or delete departments and assign a department head.
3. Choose **Employee** to add, view, update, delete, or reassign employees.
4. Use the payroll option to generate an up-to-date `payroll.txt` report with fortnightly pay per employee and totals per department and company-wide.
5. Choose **Exit** to close the application.

## Data Format

Department and employee records are stored in `startup.txt` using a simple line-based format: number of departments, followed by each department's name, location, employee count, and per-employee details (first name, last name, gender, address, salary scale).

## Authors

Group project developed by:
- 202301089
- 202302052
- 202304063
- 202302702

## Course

**Computer Programming 2 — IT7008**
