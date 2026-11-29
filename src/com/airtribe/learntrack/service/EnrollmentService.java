package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.util.IDGenerator;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;

public class EnrollmentService {

    private ArrayList<Enrollment> enrollments = new ArrayList<>();

    private StudentService studentService;
    private CourseService courseService;

    // Constructor
    public EnrollmentService(StudentService studentService,
                             CourseService courseService) {

        this.studentService = studentService;
        this.courseService = courseService;
    }

    // Enroll student in a course
    public Enrollment enrollStudent(int studentId, int courseId) {

        Student student;

        try {
            student = studentService.findStudentById(studentId);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
            return null;
        }

        Course course = courseService.findCourseById(courseId);

        if (student == null) {
            System.out.println("Student not found!");
            return null;
        }

        if (course == null) {
            System.out.println("Course not found!");
            return null;
        }

        if (!student.isActive()) {
            System.out.println("Student is inactive!");
            return null;
        }

        if (!course.isActive()) {
            System.out.println("Course is inactive!");
            return null;
        }

        int id = IDGenerator.getNextEnrollmentId();

        Enrollment enrollment =
                new Enrollment(id, studentId, courseId);

        enrollments.add(enrollment);

        return enrollment;
    }

    // View all enrollments
    public ArrayList<Enrollment> listEnrollments() {
        return new ArrayList<>(enrollments);
    }

    // View enrollments for a particular student
    public ArrayList<Enrollment> getEnrollmentsByStudentId(
            int studentId) {

        ArrayList<Enrollment> result = new ArrayList<>();

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getStudentId() == studentId) {
                result.add(enrollment);
            }
        }

        return result;
    }

    // Update enrollment status
    public boolean updateEnrollmentStatus(int enrollmentId,
                                          String status) {

        Enrollment enrollment = findEnrollmentById(enrollmentId);

        if (enrollment == null) {
            return false;
        }

        if (status == null ||
                (!status.equalsIgnoreCase("ACTIVE")
                        && !status.equalsIgnoreCase("COMPLETED")
                        && !status.equalsIgnoreCase("CANCELLED"))) {
            return false;
        }

        status = status.toUpperCase();

        enrollment.setStatus(status);

        return true;
    }

    // Find enrollment by ID
    public Enrollment findEnrollmentById(int id) {

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getId() == id) {
                return enrollment;
            }
        }

        return null;
    }
}
