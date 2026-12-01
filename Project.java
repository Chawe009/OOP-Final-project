public class Project extends Assessment {

    public Project(double score, double maxScore, double weight) {
        super(score, maxScore, weight);
    }

    @Override
    public String getAssessmentType() {
        return "Project";
    }
}