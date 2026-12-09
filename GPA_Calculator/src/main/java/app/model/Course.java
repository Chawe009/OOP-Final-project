package app.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Course {

    private String courseCode;
    private String courseName;
    private int credits;

    private ArrayList<Assessment> assessments;

    public Course(String courseCode, String courseName, int credits) {

        if (courseCode == null || courseCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Course code cannot be empty.");
        }

        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }

        if (credits <= 0) {
            throw new IllegalArgumentException("Credits must be greater than zero.");
        }

        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
        this.assessments = new ArrayList<>();
    }

    public void addAssessment(Assessment assessment) {

        if (assessment == null) {
            throw new IllegalArgumentException("Assessment cannot be null.");
        }

        double totalWeight = assessment.getWeight();

        for (Assessment existing : assessments) {
            totalWeight += existing.getWeight();
        }

        if (totalWeight > 100.000001) {
            throw new InvalidWeightException(
                "Total assessment weights cannot exceed 100%."
            );
        }

        assessments.add(assessment);
    }

    public void validateAssessmentWeights() {

        double totalWeight = 0;

        for (Assessment assessment : assessments) {
            totalWeight += assessment.getWeight();
        }

        if (Math.abs(totalWeight - 100.0) > 0.000001) {
            throw new InvalidWeightException(
                "Assessment weights must add up to 100%. Current total: "
                + totalWeight + "%"
            );
        }
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCredits() {
        return credits;
    }

    public List<Assessment> getAssessments() {
        return Collections.unmodifiableList(assessments);
    }
}