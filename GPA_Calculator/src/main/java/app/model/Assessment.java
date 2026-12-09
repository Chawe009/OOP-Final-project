package app.model;

public abstract class Assessment {

    private final String assessmentName;
    private final double score;
    private final double maxScore;
    private final double weight;

    public Assessment(String assessmentName, double score,
                      double maxScore, double weight) {

        if (assessmentName == null || assessmentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Assessment name cannot be empty.");
        }

        if (maxScore <= 0 || weight <= 0 ||
                score < 0 || score > maxScore) {
            throw new IllegalArgumentException("Invalid assessment values.");
        }

        this.assessmentName = assessmentName;
        this.score = score;
        this.maxScore = maxScore;
        this.weight = weight;
    }

    public String getAssessmentName() {
        return assessmentName;
    }

    public double getScore() {
        return score;
    }

    public double getMaxScore() {
        return maxScore;
    }

    public double getWeight() {
        return weight;
    }

    public double getPercentageScore() {
        return (score / maxScore) * 100;
    }

    public abstract String getAssessmentType();
}
