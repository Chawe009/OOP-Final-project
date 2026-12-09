package app.model;

public class Assignment extends Assessment {

    public Assignment(String name, double score, double maxScore, double weight) {
        super(name, score, maxScore, weight);
    }

    @Override
    public String getAssessmentType() {
        return "Assignment";
    }
}