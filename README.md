# LearnTrack
Student &amp; Course Management System
## Submission
Java console-based Student, Course and Enrollment Management System.
## Class Diagram

```mermaid
classDiagram
    class Person {
        -int id
        -String name
        -String email
    }

    class Student {
        -boolean active
    }

    class Course {
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }

    class Enrollment {
        -int enrollmentId
        -Student student
        -Course course
        -String status
    }

    class StudentService
    class CourseService
    class EnrollmentService
    class Main

    Person <|-- Student
    Student "1" --> "*" Enrollment
    Course "1" --> "*" Enrollment

    StudentService ..> Student
    CourseService ..> Course
    EnrollmentService ..> StudentService
    EnrollmentService ..> CourseService
    EnrollmentService ..> Enrollment

    Main ..> StudentService
    Main ..> CourseService
    Main ..> EnrollmentService
```
