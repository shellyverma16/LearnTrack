# LearnTrack — Student & Course Management System

A console-based application for managing students, courses, and enrollments, built with Core Java.

---

## Project Description

LearnTrack is a menu-driven terminal application. An admin can add students and courses, enroll students into courses, and track enrollment status. All data lives in memory for the duration of the session.

The project is intentionally focused on core Java fundamentals: OOP, collections, exception handling, enums, and clean layered design.

---

## How to Compile and Run

**Requirements:** Java 17+

```bash
# From the LearnTrack directory

# 1. Compile
javac -d out -sourcepath src src/com/airtribe/learntrack/Main.java

# 2. Run
java -cp out com.airtribe.learntrack.Main
```

Or open in IntelliJ IDEA and run `Main.java` directly.

---

## Package Structure

```
src/
└── com/
    └── airtribe/
        └── learntrack/
            ├── Main.java                     ← menu & application entry point
            │
            ├── entity/
            │   ├── Person.java               ← base class (id, name, email)
            │   ├── Student.java              ← extends Person, adds batch + active
            │   ├── Course.java               ← course details + CourseStatus
            │   └── Enrollment.java           ← links student ↔ course, EnrollmentStatus
            │
            ├── repository/                   ← in-memory data storage
            │   ├── StudentRepository.java
            │   ├── CourseRepository.java
            │   └── EnrollmentRepository.java
            │
            ├── service/                      ← business logic
            │   ├── StudentService.java
            │   ├── CourseService.java
            │   └── EnrollmentService.java
            │
            ├── exception/
            │   ├── EntityNotFoundException.java
            │   └── InvalidInputException.java
            │
            ├── util/
            │   ├── IdGenerator.java          ← static ID counters
            │   └── InputValidator.java
            │
            ├── constants/
            │   ├── AppConstants.java         ← app name, separators
            │   └── MenuOptions.java          ← menu choice constants
            │
            └── enums/
                ├── EnrollmentStatus.java     ← ACTIVE, COMPLETED, CANCELLED
                └── CourseStatus.java         ← ACTIVE, INACTIVE

docs/
├── Setup_Instructions.md
├── JVM_Basics.md
└── Design_Notes.md
```

---

## Class Diagram

```
                     ┌──────────────────────┐
                     │        Person        │
                     │──────────────────────│
                     │ - id: int            │
                     │ - firstName: String  │
                     │ - lastName: String   │
                     │ - email: String      │
                     │──────────────────────│
                     │ + getDisplayName()   │
                     └──────────┬───────────┘
                                │ extends
                    ┌───────────┴───────────┐
                    │                       │
       ┌────────────▼──────────┐   ┌────────▼────────────┐
       │        Student        │   │       Trainer*       │
       │───────────────────────│   │─────────────────────│
       │ - batch: String       │   │ - expertise: String  │
       │ - active: boolean     │   │─────────────────────│
       │───────────────────────│   │ + getDisplayName()   │
       │ + getDisplayName()    │   └─────────────────────┘
       └───────────────────────┘      (* shows hierarchy,
                                        not in main flow)

       ┌───────────────────────────┐
       │          Course           │
       │───────────────────────────│
       │ - id: int                 │
       │ - courseName: String      │
       │ - description: String     │
       │ - durationInWeeks: int    │
       │ - status: CourseStatus    │──── enum CourseStatus
       └───────────────────────────┘         ACTIVE | INACTIVE

       ┌───────────────────────────┐
       │        Enrollment         │
       │───────────────────────────│
       │ - id: int                 │
       │ - studentId: int          │──── references Student.id
       │ - courseId: int           │──── references Course.id
       │ - enrollmentDate: String  │
       │ - status: EnrollmentStatus│──── enum EnrollmentStatus
       └───────────────────────────┘     ACTIVE | COMPLETED | CANCELLED

  ┌─────────────────────────────────────────────────────────┐
  │                     Repositories                        │
  │   StudentRepository  CourseRepository  EnrollmentRepo   │
  │   (hold ArrayList, provide save / findById / findAll)   │
  └─────────────────────────────────────────────────────────┘

  ┌─────────────────────────────────────────────────────────┐
  │                       Services                          │
  │   StudentService  CourseService  EnrollmentService      │
  │   (business logic, validation, call repositories)       │
  └─────────────────────────────────────────────────────────┘

  ┌───────────────────────┐   ┌──────────────────────────┐
  │      IdGenerator      │   │      InputValidator      │
  │  static int counters  │   │  static helper methods   │
  │  getNextStudentId()   │   │  isNullOrEmpty()         │
  │  getNextCourseId()    │   │  isValidEmail()          │
  │  getNextEnrollId()    │   │  isPositiveNumber()      │
  └───────────────────────┘   └──────────────────────────┘
```

---

## Features

**Student Management**
- Add a student (with or without email — constructor overloading)
- View all students (formatted table)
- Search by ID
- Update name / email
- Deactivate (soft delete — `active = false`)

**Course Management**
- Add a course
- View all courses with status
- Activate / Deactivate

**Enrollment Management**
- Enroll a student (validates both are active, blocks duplicates)
- View all enrollments for a student
- Mark as Completed or Cancelled

---

## Key Design Decisions

See [docs/Design_Notes.md](docs/Design_Notes.md) for the reasoning behind:
- ArrayList vs arrays
- How static members are used in `IdGenerator` and `MenuOptions`
- Where inheritance was applied and what it gave us

---

## Documentation

- [docs/Setup_Instructions.md](docs/Setup_Instructions.md) — JDK setup, Hello World, compile/run steps
- [docs/JVM_Basics.md](docs/JVM_Basics.md) — JDK vs JRE vs JVM, bytecode, write once run anywhere
- [docs/Design_Notes.md](docs/Design_Notes.md) — design decisions
