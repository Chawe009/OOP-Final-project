public class MidSemesterExam extends Assessment {

    public static final double WEIGHT = 0.20;

    public MidSemesterExam(String name, double score, double maxScore) {
        super(name, score, maxScore, WEIGHT);
    }

    @Override
    public String getAssessmentType() {
        return "MidSemesterExam";
    }
}