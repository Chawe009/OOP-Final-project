public class Project extends Assessment {

    public static final double WEIGHT = 0.10;

    public Project(String name, double score, double maxScore) {
        super(name, score, maxScore, WEIGHT);
    }

    @Override
    public String getAssessmentType() {
        return "Project";
    }
}