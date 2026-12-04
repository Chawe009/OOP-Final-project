public abstract class Assessment {

    private String name;
    private double score;
    private double maxScore;
    private double weight;

    public Assessment(double score, double maxScore, double weight) {

        validateScore(score, maxScore);
        validateWeight(weight);

        this.score = score;
        this.maxScore = maxScore;
        this.weight = weight;
    }

    private void validateScore(double score, double maxScore) {

        if (maxScore <= 0) {
            throw new InvalidScoreException(
                "Maximum score must be greater than zero."
            );
        }

        if (score < 0 || score > maxScore) {
            throw new InvalidScoreException(
                "Score must be between 0 and " + maxScore
            );
        }
    }

    private void validateWeight(double weight) {

        if (weight <= 0 || weight > 100) {
            throw new InvalidWeightException(
                "Assessment weight must be greater than 0 and no more than 100."
            );
        }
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

    public void setScore(double score) {
        validateScore(score, this.maxScore);
        this.score = score;
    }

    public void setWeight(double weight) {
        validateWeight(weight);
        this.weight = weight;
    }

    public double getPercentageScore() {
        return (score / maxScore) * 100;
    }

    public abstract String getAssessmentType();
}