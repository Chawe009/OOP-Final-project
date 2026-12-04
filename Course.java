import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Course {

    private final String code;
    private final String name;
    private final int creditHours;

    private final ArrayList<Assessment> assessments;

    private Double attendanceScore;

    public static final double ATTENDANCE_WEIGHT = 0.05;

    public Course(String code, String name, int creditHours) {

        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Course code cannot be empty.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }

        if (creditHours <= 0) {
            throw new IllegalArgumentException("Credit hours must be greater than zero.");
        }

        this.code = code;
        this.name = name;
        this.creditHours = creditHours;
        this.assessments = new ArrayList<>();
        this.attendanceScore = null;
    }

    public void addAssessment(Assessment assessment) {

        if (assessment == null) {
            throw new IllegalArgumentException("Assessment cannot be null.");
        }

        if (assessment instanceof MidSemesterExam) {
            for (Assessment existing : assessments) {
                if (existing instanceof MidSemesterExam) {
                    throw new IllegalArgumentException(
                        "A course can only have one mid-semester exam."
                    );
                }
            }
        }

        if (assessment instanceof FinalExam) {
            for (Assessment existing : assessments) {
                if (existing instanceof FinalExam) {
                    throw new IllegalArgumentException(
                        "A course can only have one final exam."
                    );
                }
            }
        }

        assessments.add(assessment);
    }

    public void setAttendanceScore(double score) {

        if (score < 0 || score > 100) {
            throw new IllegalArgumentException(
                "Attendance score must be between 0 and 100."
            );
        }

        this.attendanceScore = score;
    }

    public boolean hasAttendanceScore() {
        return attendanceScore != null;
    }

    public Double getAttendanceScore() {
        return attendanceScore;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public List<Assessment> getAssessments() {
        return Collections.unmodifiableList(assessments);
    }

    public List<Double> getAssessmentPercentages(String assessmentType) {

        if (assessmentType == null) {
            throw new IllegalArgumentException("Assessment type cannot be null.");
        }

        ArrayList<Double> percentages = new ArrayList<>();

        for (Assessment assessment : assessments) {
            if (assessment.getAssessmentType().equalsIgnoreCase(assessmentType)) {
                percentages.add(assessment.getPercentageScore());
            }
        }

        return Collections.unmodifiableList(percentages);
    }

    public void validateWeights() {

        double totalWeight =
                Quiz.WEIGHT
                + Assignment.WEIGHT
                + Project.WEIGHT
                + MidSemesterExam.WEIGHT
                + FinalExam.WEIGHT
                + ATTENDANCE_WEIGHT;

        if (Math.abs(totalWeight - 1.0) > 0.000001) {
            throw new IllegalStateException(
                "Assessment category weights must add up to 100%."
            );
        }
    }
}