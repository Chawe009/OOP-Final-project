public class FinalExam extends Assessment {

    public static final double WEIGHT = 0.30;

    public FinalExam(String name, double score, double maxScore) {
        super(name, score, maxScore, WEIGHT);
    }

    @Override
    public String getAssessmentType() {
        return "FinalExam";
    }
}