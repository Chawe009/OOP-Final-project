
package app.model;

public class FinalExam extends Assessment {

    public FinalExam(String assessmentName, double score,
                     double maxScore, double weight) {
        super(assessmentName, score, maxScore, weight);
    }

    @Override
    public String getAssessmentType() {
        return "Final Exam";
    }
}
