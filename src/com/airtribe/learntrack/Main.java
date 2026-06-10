package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class Main {

    static StudentService studentService = new StudentService(new StudentRepository());
    static CourseService courseService = new CourseService(new CourseRepository());
    static EnrollmentService enrollmentService = new EnrollmentService(new EnrollmentRepository());
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println(AppConstants.LINE);
        System.out.println("     Welcome to " + AppConstants.APP_NAME + " v" + AppConstants.APP_VERSION);
        System.out.println(AppConstants.LINE);

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter your choice: ");

            if (choice == MenuOptions.STUDENT_MANAGEMENT) {
                studentMenu();
            } else if (choice == MenuOptions.COURSE_MANAGEMENT) {
                courseMenu();
            } else if (choice == MenuOptions.ENROLLMENT_MANAGEMENT) {
                enrollmentMenu();
            } else if (choice == MenuOptions.EXIT) {
                running = false;
                System.out.println("\nGoodbye!");
            } else {
                System.out.println("Invalid option. Please choose 0–3.");
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("0. Exit");
    }

    // ─────────────────────────────────────────────────────
    //  Student Menu
    // ─────────────────────────────────────────────────────

    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add new student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Update student details");
            System.out.println("5. Deactivate a student");
            System.out.println("0. Back");

            int choice = readInt("Enter your choice: ");

            if (choice == MenuOptions.ADD_STUDENT) {
                addStudent();
            } else if (choice == MenuOptions.VIEW_ALL_STUDENTS) {
                listStudents();
            } else if (choice == MenuOptions.SEARCH_STUDENT_BY_ID) {
                searchStudentById();
            } else if (choice == MenuOptions.UPDATE_STUDENT) {
                updateStudent();
            } else if (choice == MenuOptions.DEACTIVATE_STUDENT) {
                deactivateStudent();
            } else if (choice == MenuOptions.BACK) {
                back = true;
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    private static void addStudent() {
        System.out.println("\n-- Add New Student --");
        String firstName = readString("First Name: ");
        String lastName  = readString("Last Name: ");
        String email     = readString("Email (press Enter to skip): ");
        String batch     = readString("Batch (e.g. Batch-2024-A): ");

        try {
            Student student;
            if (email.isEmpty()) {
                student = studentService.addStudent(firstName, lastName, batch);
            } else {
                student = studentService.addStudent(firstName, lastName, email, batch);
            }
            System.out.println("Student added! ID: " + student.getId() + "  Name: " + student.getDisplayName());
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void listStudents() {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n-- All Students --");
        System.out.printf("%-5s %-22s %-26s %-16s %-6s%n", "ID", "Name", "Email", "Batch", "Active");
        System.out.println(AppConstants.SEPARATOR);
        for (Student s : students) {
            String email = s.getEmail() != null ? s.getEmail() : "N/A";
            System.out.printf("%-5d %-22s %-26s %-16s %-6s%n",
                    s.getId(), s.getDisplayName(), email, s.getBatch(), s.isActive() ? "Yes" : "No");
        }
    }

    private static void searchStudentById() {
        int id = readInt("Enter Student ID: ");
        try {
            Student s = studentService.findById(id);
            System.out.println("\n  ID     : " + s.getId());
            System.out.println("  Name   : " + s.getDisplayName());
            System.out.println("  Email  : " + (s.getEmail() != null ? s.getEmail() : "N/A"));
            System.out.println("  Batch  : " + s.getBatch());
            System.out.println("  Active : " + (s.isActive() ? "Yes" : "No"));
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateStudent() {
        int id = readInt("Enter Student ID to update: ");
        try {
            studentService.findById(id);
            System.out.println("Leave a field blank to keep the current value.");
            String firstName = readString("New First Name: ");
            String lastName  = readString("New Last Name: ");
            String email     = readString("New Email: ");
            studentService.updateStudent(id, firstName, lastName, email);
            System.out.println("Student updated successfully.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        int id = readInt("Enter Student ID to deactivate: ");
        try {
            studentService.deactivateStudent(id);
            System.out.println("Student deactivated.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────────────
    //  Course Menu
    // ─────────────────────────────────────────────────────

    private static void courseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add new course");
            System.out.println("2. View all courses");
            System.out.println("3. Activate a course");
            System.out.println("4. Deactivate a course");
            System.out.println("0. Back");

            int choice = readInt("Enter your choice: ");

            if (choice == MenuOptions.ADD_COURSE) {
                addCourse();
            } else if (choice == MenuOptions.VIEW_ALL_COURSES) {
                listCourses();
            } else if (choice == MenuOptions.ACTIVATE_COURSE) {
                activateCourse();
            } else if (choice == MenuOptions.DEACTIVATE_COURSE) {
                deactivateCourse();
            } else if (choice == MenuOptions.BACK) {
                back = true;
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    private static void addCourse() {
        System.out.println("\n-- Add New Course --");
        String name        = readString("Course Name: ");
        String description = readString("Description: ");
        int duration       = readInt("Duration (weeks): ");

        try {
            Course c = courseService.addCourse(name, description, duration);
            System.out.println("Course added! ID: " + c.getId() + "  Name: " + c.getCourseName());
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void listCourses() {
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        System.out.println("\n-- All Courses --");
        System.out.printf("%-5s %-28s %-8s %-8s%n", "ID", "Course Name", "Weeks", "Status");
        System.out.println(AppConstants.SEPARATOR);
        for (Course c : courses) {
            System.out.printf("%-5d %-28s %-8d %-8s%n",
                    c.getId(), c.getCourseName(), c.getDurationInWeeks(), c.getStatus());
        }
    }

    private static void activateCourse() {
        int id = readInt("Enter Course ID to activate: ");
        try {
            courseService.activateCourse(id);
            System.out.println("Course activated.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deactivateCourse() {
        int id = readInt("Enter Course ID to deactivate: ");
        try {
            courseService.deactivateCourse(id);
            System.out.println("Course deactivated.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────────────
    //  Enrollment Menu
    // ─────────────────────────────────────────────────────

    private static void enrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll student in a course");
            System.out.println("2. View enrollments for a student");
            System.out.println("3. Mark enrollment as Completed");
            System.out.println("4. Cancel an enrollment");
            System.out.println("0. Back");

            int choice = readInt("Enter your choice: ");

            if (choice == MenuOptions.ENROLL_STUDENT) {
                enrollStudent();
            } else if (choice == MenuOptions.VIEW_ENROLLMENTS_FOR_STUDENT) {
                viewEnrollmentsForStudent();
            } else if (choice == MenuOptions.MARK_ENROLLMENT_COMPLETED) {
                markEnrollmentCompleted();
            } else if (choice == MenuOptions.CANCEL_ENROLLMENT) {
                cancelEnrollment();
            } else if (choice == MenuOptions.BACK) {
                back = true;
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    private static void enrollStudent() {
        int studentId = readInt("Enter Student ID: ");
        int courseId  = readInt("Enter Course ID: ");
        try {
            Student student = studentService.findById(studentId);
            Course course   = courseService.findById(courseId);
            Enrollment e    = enrollmentService.enroll(student, course);
            System.out.println("Enrolled! Enrollment ID: " + e.getId() + "  Date: " + e.getEnrollmentDate());
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewEnrollmentsForStudent() {
        int studentId = readInt("Enter Student ID: ");
        try {
            studentService.findById(studentId);
            List<Enrollment> enrollments = enrollmentService.getEnrollmentsForStudent(studentId);
            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found for this student.");
                return;
            }
            System.out.println("\n-- Enrollments --");
            System.out.printf("%-5s %-12s %-12s %-14s %-12s%n",
                    "ID", "Student ID", "Course ID", "Date", "Status");
            System.out.println(AppConstants.SEPARATOR);
            for (Enrollment e : enrollments) {
                System.out.printf("%-5d %-12d %-12d %-14s %-12s%n",
                        e.getId(), e.getStudentId(), e.getCourseId(),
                        e.getEnrollmentDate(), e.getStatus());
            }
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void markEnrollmentCompleted() {
        int enrollmentId = readInt("Enter Enrollment ID: ");
        try {
            enrollmentService.markCompleted(enrollmentId);
            System.out.println("Enrollment marked as COMPLETED.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void cancelEnrollment() {
        int enrollmentId = readInt("Enter Enrollment ID: ");
        try {
            enrollmentService.cancelEnrollment(enrollmentId);
            System.out.println("Enrollment cancelled.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────────────
    //  Input helpers
    // ─────────────────────────────────────────────────────

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
