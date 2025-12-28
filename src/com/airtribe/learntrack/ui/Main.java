package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.service.*;
import com.airtribe.learntrack.exception.*;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to LearnTrack ===");
        
        while (true) {
            try {
                showMainMenu();
                int choice = Integer.parseInt(scanner.nextLine());
                handleMainMenu(choice);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void showMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    private static void handleMainMenu(int choice) {
        switch (choice) {
            case 1: studentMenu(); break;
            case 2: courseMenu(); break;
            case 3: enrollmentMenu(); break;
            case 4: 
                System.out.println("Thank you for using LearnTrack!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    private static void studentMenu() {
        while (true) {
            System.out.println("\n=== Student Management ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Deactivate Student");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose an option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1: addStudent(); break;
                    case 2: viewAllStudents(); break;
                    case 3: searchStudent(); break;
                    case 4: deactivateStudent(); break;
                    case 5: return;
                    default: System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static void addStudent() {
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Email (optional, press Enter to skip): ");
        String email = scanner.nextLine();
        System.out.print("Batch: ");
        String batch = scanner.nextLine();

        Student student;
        if (email.trim().isEmpty()) {
            student = studentService.addStudent(firstName, lastName, batch);
        } else {
            student = studentService.addStudent(firstName, lastName, email, batch);
        }
        System.out.println("Student added successfully: " + student);
    }

    private static void viewAllStudents() {
        ArrayList<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.println("\n=== All Students ===");
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }

    private static void searchStudent() {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            Student student = studentService.findStudentById(id);
            System.out.println("Student found: " + student);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void deactivateStudent() {
        try {
            System.out.print("Enter Student ID to deactivate: ");
            int id = Integer.parseInt(scanner.nextLine());
            studentService.deactivateStudent(id);
            System.out.println("Student deactivated successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void courseMenu() {
        while (true) {
            System.out.println("\n=== Course Management ===");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Toggle Course Status");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose an option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1: addCourse(); break;
                    case 2: viewAllCourses(); break;
                    case 3: toggleCourseStatus(); break;
                    case 4: return;
                    default: System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static void addCourse() {
        System.out.print("Course Name: ");
        String courseName = scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();
        System.out.print("Duration (weeks): ");
        try {
            int duration = Integer.parseInt(scanner.nextLine());
            Course course = courseService.addCourse(courseName, description, duration);
            System.out.println("Course added successfully: " + course);
        } catch (NumberFormatException e) {
            System.out.println("Invalid duration format.");
        }
    }

    private static void viewAllCourses() {
        ArrayList<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            System.out.println("\n=== All Courses ===");
            for (Course course : courses) {
                System.out.println(course);
            }
        }
    }

    private static void toggleCourseStatus() {
        try {
            System.out.print("Enter Course ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            courseService.toggleCourseStatus(id);
            System.out.println("Course status updated successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void enrollmentMenu() {
        while (true) {
            System.out.println("\n=== Enrollment Management ===");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View Student Enrollments");
            System.out.println("3. Update Enrollment Status");
            System.out.println("4. View All Enrollments");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose an option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1: enrollStudent(); break;
                    case 2: viewStudentEnrollments(); break;
                    case 3: updateEnrollmentStatus(); break;
                    case 4: viewAllEnrollments(); break;
                    case 5: return;
                    default: System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static void enrollStudent() {
        try {
            System.out.print("Student ID: ");
            int studentId = Integer.parseInt(scanner.nextLine());
            System.out.print("Course ID: ");
            int courseId = Integer.parseInt(scanner.nextLine());
            
            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("Enrollment successful: " + enrollment);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void viewStudentEnrollments() {
        try {
            System.out.print("Enter Student ID: ");
            int studentId = Integer.parseInt(scanner.nextLine());
            ArrayList<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
            
            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found for this student.");
            } else {
                System.out.println("\n=== Student Enrollments ===");
                for (Enrollment enrollment : enrollments) {
                    System.out.println(enrollment);
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
        }
    }

    private static void updateEnrollmentStatus() {
        try {
            System.out.print("Enrollment ID: ");
            int enrollmentId = Integer.parseInt(scanner.nextLine());
            System.out.print("New Status (ACTIVE/COMPLETED/CANCELLED): ");
            String status = scanner.nextLine().toUpperCase();
            
            enrollmentService.updateEnrollmentStatus(enrollmentId, status);
            System.out.println("Enrollment status updated successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void viewAllEnrollments() {
        ArrayList<Enrollment> enrollments = enrollmentService.getAllEnrollments();
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
        } else {
            System.out.println("\n=== All Enrollments ===");
            for (Enrollment enrollment : enrollments) {
                System.out.println(enrollment);
            }
        }
    }
}