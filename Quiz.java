public class Quiz extends Assessment {

    public Quiz(double score, double maxScore, double weight) {
        super(score, maxScore, weight);
    }

    @Override
    public String getAssessmentType() {
        return "Quiz";
    }
}