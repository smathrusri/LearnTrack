package com.airtribe.learntrack.util;

public class IDGenerator {

    // Static ID counters
    private static int studentIdCounter = 100;
    private static int courseIdCounter = 200;
    private static int enrollmentIdCounter = 300;

    // Generate student ID
    public static int getNextStudentId() {
        return ++studentIdCounter;
    }

    // Generate course ID
    public static int getNextCourseId() {
        return ++courseIdCounter;
    }

    // Generate enrollment ID
    public static int getNextEnrollmentId() {
        return ++enrollmentIdCounter;
    }
}
