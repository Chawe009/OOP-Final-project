package app.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Semester {

    private String semesterName;
    private ArrayList<Course> courses;

    public Semester(String semesterName) {

        if (semesterName == null || semesterName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Semester name cannot be empty."
            );
        }

        this.semesterName = semesterName;
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {

        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null.");
        }

        for (Course existing : courses) {
            if (existing.getCourseCode().equalsIgnoreCase(
                    course.getCourseCode())) {
                throw new IllegalArgumentException(
                    "This course has already been added to the semester."
                );
            }
        }

        courses.add(course);
    }

    public String getSemesterName() {
        return semesterName;
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }
}