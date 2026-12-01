public class FinalExam extends Assessment {

    public FinalExam(double score, double maxScore, double weight) {
        super(score, maxScore, weight);
    }

    @Override
    public String getAssessmentType() {
        return "Final Exam";
    }
}