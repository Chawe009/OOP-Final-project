
package app.model;

public class Quiz extends Assessment {

    public Quiz(String assessmentName, double score,
                double maxScore, double weight) {
        super(assessmentName, score, maxScore, weight);
    }

    @Override
    public String getAssessmentType() {
        return "Quiz";
    }
}
