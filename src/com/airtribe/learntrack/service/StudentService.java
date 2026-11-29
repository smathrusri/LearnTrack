package com.airtribe.learntrack.service;


import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.util.IDGenerator;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;

public class StudentService {

    // Store students in an ArrayList
    private ArrayList<Student> students = new ArrayList<>();

    // Add student with email
    public Student addStudent(String firstName, String lastName,
                              String email, String batch) {

        int id = IDGenerator.getNextStudentId();

        Student student = new Student(
                id, firstName, lastName, email, batch
        );

        students.add(student);

        return student;
    }

    // Add student without email (method overloading)
    public Student addStudent(String firstName, String lastName,
                              String batch) {

        int id = IDGenerator.getNextStudentId();

        Student student = new Student(
                id, firstName, lastName, batch
        );

        students.add(student);

        return student;
    }

    // View all students
    public ArrayList<Student> listStudents() {
        return new ArrayList<>(students);
    }

    // Search student by ID

    public Student findStudentById(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        throw new EntityNotFoundException(
                "Student with ID " + id + " not found!"
        );
    }



    public boolean updateStudent(int id, String firstName,
                                 String lastName, String email,
                                 String batch) {
        try {
            Student student = findStudentById(id);

            student.setFirstName(firstName);
            student.setLastName(lastName);
            student.setEmail(email);
            student.setBatch(batch);

            return true;

        } catch (EntityNotFoundException e) {
            return false;
        }
    }

    public boolean deactivateStudent(int id) {
        try {
            Student student = findStudentById(id);
            student.setActive(false);
            return true;

        } catch (EntityNotFoundException e) {
            return false;
        }
    }

    public boolean removeStudent(int id) {
        try {
            Student student = findStudentById(id);
            students.remove(student);
            return true;

        } catch (EntityNotFoundException e) {
            return false;
        }
    }

}