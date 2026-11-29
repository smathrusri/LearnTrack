
package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.util.IDGenerator;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    // Store courses
    private ArrayList<Course> courses = new ArrayList<>();

    // Add a new course
    public Course addCourse(String courseName,
                            String description,
                            int durationInWeeks) {

        int id = IDGenerator.getNextCourseId();

        Course course = new Course(
                id, courseName, description, durationInWeeks
        );

        courses.add(course);

        return course;
    }

    // View all courses
    public ArrayList<Course> listCourses() {
        return new ArrayList<>(courses);
    }

    // Find course by ID
    public Course findCourseById(int id) {

        for (Course course : courses) {

            if (course.getId() == id) {
                return course;
            }
        }

        return null;
    }

    // Update course details
    public boolean updateCourse(int id, String courseName,
                                String description,
                                int durationInWeeks) {

        Course course = findCourseById(id);

        if (course == null) {
            return false;
        }

        course.setCourseName(courseName);
        course.setDescription(description);
        course.setDurationInWeeks(durationInWeeks);

        return true;
    }

    // Activate course
    public boolean activateCourse(int id) {

        Course course = findCourseById(id);

        if (course == null) {
            return false;
        }

        course.setActive(true);

        return true;
    }

    // Deactivate course
    public boolean deactivateCourse(int id) {

        Course course = findCourseById(id);

        if (course == null) {
            return false;
        }

        course.setActive(false);

        return true;
    }

    // Remove course permanently
    public boolean removeCourse(int id) {

        Course course = findCourseById(id);

        if (course == null) {
            return false;
        }

        courses.remove(course);

        return true;
    }




}
