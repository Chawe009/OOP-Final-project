import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student {

    private String studentName;
    private ArrayList<Semester> semesters;

    public Student(String studentName) {

        if (studentName == null || studentName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Student name cannot be empty."
            );
        }

        this.studentName = studentName;
        this.semesters = new ArrayList<>();
    }

    public void addSemester(Semester semester) {

        if (semester == null) {
            throw new IllegalArgumentException("Semester cannot be null.");
        }

        semesters.add(semester);
    }

    public String getStudentName() {
        return studentName;
    }

    public List<Semester> getSemesters() {
        return Collections.unmodifiableList(semesters);
    }
}