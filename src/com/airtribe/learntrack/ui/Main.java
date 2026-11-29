
package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static StudentService studentService =
            new StudentService();

    private static CourseService courseService =
            new CourseService();

    private static EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== LEARNTRACK =====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    studentMenu();
                    break;

                case 2:
                    courseMenu();
                    break;

                case 3:
                    enrollmentMenu();
                    break;

                case 0:
                    System.out.println("Thank you for using LearnTrack!");
                    break;

                default:
                    System.out.println("Invalid menu option!");
            }

        } while (choice != 0);
    }

    private static void studentMenu() {

        int choice;

        do {
            System.out.println("\n--- STUDENT MANAGEMENT ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Deactivate Student");
            System.out.println("0. Back to Main Menu");

            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    deactivateStudent();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid option!");
            }

        } while (choice != 0);
    }

    private static void courseMenu() {
        while (true) {
            System.out.println("\n===== Course Management =====");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Search Course by ID");
            System.out.println("4. Update Course");
            System.out.println("5. Deactivate Course");
            System.out.println("6. Activate Course");
            System.out.println("7. Remove Course");
            System.out.println("0. Back to Main Menu");

            int choice = readInt();

            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewCourses();
                    break;
                case 3:
                    searchCourse();
                    break;
                case 4:
                    updateCourse();
                    break;
                case 5:
                    deactivateCourse();
                    break;
                case 6:
                    activateCourse();
                    break;
                case 7:
                    removeCourse();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }



    private static void addStudent() {

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter batch: ");
        String batch = scanner.nextLine();

        Student student = studentService.addStudent(
                firstName, lastName, email, batch
        );

        System.out.println("Student added successfully!");
        System.out.println("Generated Student ID: " + student.getId());
    }

    private static void viewStudents() {

        if (studentService.listStudents().isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student student : studentService.listStudents()) {

            System.out.println("\nStudent ID: " + student.getId());
            System.out.println("Name: " + student.getDisplayName());
            System.out.println("Email: " + student.getEmail());
            System.out.println("Batch: " + student.getBatch());
            System.out.println("Active: " + student.isActive());
        }
    }

    private static void searchStudent() {

        System.out.print("Enter student ID: ");
        int id = readInt();

        try {
            Student student = studentService.findStudentById(id);

            System.out.println("Name: " + student.getDisplayName());
            System.out.println("Email: " + student.getEmail());
            System.out.println("Batch: " + student.getBatch());
            System.out.println("Active: " + student.isActive());

        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void deactivateStudent() {

        System.out.print("Enter student ID: ");
        int id = readInt();

        if (studentService.deactivateStudent(id)) {
            System.out.println("Student deactivated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    private static int readInt() {

        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                return value;

            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Enter a number: ");
            }
        }
    }

    private static void viewCourses() {
        System.out.println("\n--- All Courses ---");

        List<Course> courses = courseService.listCourses();

        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        for (Course course : courses) {
            System.out.println("ID: " + course.getId());
            System.out.println("Name: " + course.getCourseName());
            System.out.println("Description: " + course.getDescription());
            System.out.println("Duration: " + course.getDurationInWeeks() + " weeks");
            System.out.println("Active: " + course.isActive());
            System.out.println("----------------------");
        }
    }

    private static void addCourse() {
        System.out.println("\n--- Add New Course ---");

        System.out.print("Enter course name: ");
        String courseName = scanner.nextLine();

        System.out.print("Enter course description: ");
        String description = scanner.nextLine();

        System.out.print("Enter duration in weeks: ");
        int duration = readInt();

        Course course = courseService.addCourse(
                courseName,
                description,
                duration
        );

        System.out.println("Course added successfully!");
        System.out.println("Course ID: " + course.getId());
    }

    private static void searchCourse() {
        System.out.println("\n--- Search Course ---");

        System.out.print("Enter Course ID: ");
        int id = readInt();

        Course course = courseService.findCourseById(id);

        if (course == null) {
            System.out.println("Course not found!");
            return;
        }

        System.out.println("\nCourse Details:");
        System.out.println("ID: " + course.getId());
        System.out.println("Name: " + course.getCourseName());
        System.out.println("Description: " + course.getDescription());
        System.out.println("Duration: " + course.getDurationInWeeks() + " weeks");
        System.out.println("Active: " + course.isActive());
    }

    private static void updateCourse() {
        System.out.println("\n--- Update Course ---");

        System.out.print("Enter Course ID: ");
        int id = readInt();

        Course existingCourse = courseService.findCourseById(id);

        if (existingCourse == null) {
            System.out.println("Course not found!");
            return;
        }

        System.out.print("Enter new course name: ");
        String courseName = scanner.nextLine();

        System.out.print("Enter new description: ");
        String description = scanner.nextLine();

        System.out.print("Enter new duration in weeks: ");
        int duration = readInt();

        boolean updated = courseService.updateCourse(
                id, courseName, description, duration
        );

        if (updated) {
            System.out.println("Course updated successfully!");
        } else {
            System.out.println("Unable to update course.");
        }
    }

    private static void deactivateCourse() {
        System.out.println("\n--- Deactivate Course ---");

        System.out.print("Enter Course ID: ");
        int id = readInt();

        boolean deactivated = courseService.deactivateCourse(id);

        if (deactivated) {
            System.out.println("Course deactivated successfully!");
        } else {
            System.out.println("Course not found!");
        }
    }

    private static void activateCourse() {
        System.out.println("\n--- Activate Course ---");

        System.out.print("Enter Course ID: ");
        int id = readInt();

        boolean activated = courseService.activateCourse(id);

        if (activated) {
            System.out.println("Course activated successfully!");
        } else {
            System.out.println("Course not found!");
        }
    }

    private static void removeCourse() {
        System.out.println("\n--- Remove Course ---");

        System.out.print("Enter Course ID: ");
        int id = readInt();

        boolean removed = courseService.removeCourse(id);

        if (removed) {
            System.out.println("Course removed successfully!");
        } else {
            System.out.println("Course not found!");
        }
    }

    private static void enrollmentMenu() {
        while (true) {
            System.out.println("\n===== Enrollment Management =====");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View All Enrollments");
            System.out.println("3. View Enrollments by Student ID");
            System.out.println("4. Search Enrollment by ID");
            System.out.println("5. Update Enrollment Status");
            System.out.println("6. Cancel Enrollment");
            System.out.println("0. Back to Main Menu");

            int choice = readInt();

            switch (choice) {
                case 1:
                    enrollStudent();
                    break;
                case 2:
                    viewEnrollments();
                    break;
                case 3:
                    viewStudentEnrollments();
                    break;
                case 4:
                    searchEnrollment();
                    break;
                case 5:
                    updateEnrollmentStatus();
                    break;
                case 6:
                    cancelEnrollment();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
    private static void enrollStudent() {
        System.out.println("\n--- Enroll Student in Course ---");

        System.out.print("Enter Student ID: ");
        int studentId = readInt();

        System.out.print("Enter Course ID: ");
        int courseId = readInt();

        Enrollment enrollment = enrollmentService.enrollStudent(
                studentId, courseId
        );

        if (enrollment != null) {
            System.out.println("Student enrolled successfully!");
            System.out.println("Enrollment ID: " + enrollment.getId());
        } else {
            System.out.println("Enrollment failed. Check student and course details.");
        }
    }

    private static void viewEnrollments() {
        System.out.println("\n--- All Enrollments ---");

        List<Enrollment> enrollments = enrollmentService.listEnrollments();

        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }

        for (Enrollment enrollment : enrollments) {
            System.out.println("Enrollment ID: " + enrollment.getId());
            System.out.println("Student ID: " + enrollment.getStudentId());
            System.out.println("Course ID: " + enrollment.getCourseId());
            System.out.println("Enrollment Date: " + enrollment.getEnrollmentDate());
            System.out.println("Status: " + enrollment.getStatus());
            System.out.println("---------------------------");
        }
    }

    private static void viewStudentEnrollments() {
        System.out.println("\n--- Student Enrollments ---");

        System.out.print("Enter Student ID: ");
        int studentId = readInt();

        List<Enrollment> enrollments =
                enrollmentService.getEnrollmentsByStudentId(studentId);

        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for this student.");
            return;
        }

        for (Enrollment enrollment : enrollments) {
            System.out.println("Enrollment ID: " + enrollment.getId());
            System.out.println("Course ID: " + enrollment.getCourseId());
            System.out.println("Date: " + enrollment.getEnrollmentDate());
            System.out.println("Status: " + enrollment.getStatus());
            System.out.println("---------------------------");
        }
    }

    private static void searchEnrollment() {
        System.out.println("\n--- Search Enrollment ---");

        System.out.print("Enter Enrollment ID: ");
        int id = readInt();

        Enrollment enrollment = enrollmentService.findEnrollmentById(id);

        if (enrollment == null) {
            System.out.println("Enrollment not found!");
            return;
        }

        System.out.println("Enrollment ID: " + enrollment.getId());
        System.out.println("Student ID: " + enrollment.getStudentId());
        System.out.println("Course ID: " + enrollment.getCourseId());
        System.out.println("Enrollment Date: " + enrollment.getEnrollmentDate());
        System.out.println("Status: " + enrollment.getStatus());
    }

    private static void updateEnrollmentStatus() {
        System.out.println("\n--- Update Enrollment Status ---");

        System.out.print("Enter Enrollment ID: ");
        int id = readInt();

        System.out.println("Choose new status:");
        System.out.println("1. ACTIVE");
        System.out.println("2. COMPLETED");
        System.out.println("3. CANCELLED");

        int choice = readInt();

        String status;

        switch (choice) {
            case 1:
                status = "ACTIVE";
                break;
            case 2:
                status = "COMPLETED";
                break;
            case 3:
                status = "CANCELLED";
                break;
            default:
                System.out.println("Invalid status choice!");
                return;
        }

        boolean updated =
                enrollmentService.updateEnrollmentStatus(id, status);

        if (updated) {
            System.out.println("Enrollment status updated successfully!");
        } else {
            System.out.println("Enrollment not found!");
        }
    }

    private static void cancelEnrollment() {
        System.out.println("\n--- Cancel Enrollment ---");

        System.out.print("Enter Enrollment ID: ");
        int id = readInt();

        boolean cancelled =
                enrollmentService.updateEnrollmentStatus(id, "CANCELLED");

        if (cancelled) {
            System.out.println("Enrollment cancelled successfully!");
        } else {
            System.out.println("Enrollment not found!");
        }
    }

}
