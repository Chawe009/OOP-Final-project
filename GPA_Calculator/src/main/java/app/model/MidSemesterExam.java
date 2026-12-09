
package app.model;

public class MidSemesterExam extends Assessment {

    public MidSemesterExam(String assessmentName, double score,
                           double maxScore, double weight) {
        super(assessmentName, score, maxScore, weight);
    }

    @Override
    public String getAssessmentType() {
        return "Midsemester Exam";
    }
}
