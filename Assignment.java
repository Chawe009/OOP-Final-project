public class Assignment extends Assessment {

    public static final double WEIGHT = 0.15;

    public Assignment(String name, double score, double maxScore) {
        super(name, score, maxScore, WEIGHT);
    }

    @Override
    public String getAssessmentType() {
        return "Assignment";
    }
}