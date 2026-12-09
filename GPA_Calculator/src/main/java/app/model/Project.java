
package app.model;

public class Project extends Assessment {

    public Project(String assessmentName, double score,
                   double maxScore, double weight) {
        super(assessmentName, score, maxScore, weight);
    }

    @Override
    public String getAssessmentType() {
        return "Project";
    }
}
