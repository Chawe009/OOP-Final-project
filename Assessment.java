
public abstract class Assessment {

    private final String name;
    private final double score;
    private final double maxScore;
    private final double weight;

    public Assessment(String name, double score, double maxScore, double weight) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Assessment name cannot be empty.");
        }

        if (maxScore <= 0) {
            throw new IllegalArgumentException("Maximum score must be greater than zero.");
        }

        if (score < 0 || score > maxScore) {
            throw new IllegalArgumentException("Score must be between 0 and the maximum score.");
        }

        if (weight <= 0 || weight > 1) {
            throw new IllegalArgumentException("Weight must be greater than 0 and cannot exceed 1.");
        }

        this.name = name;
        this.score = score;
        this.maxScore = maxScore;
        this.weight = weight;
    }

    public String getName() {
        return name;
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