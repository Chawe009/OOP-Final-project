package app.util;

import app.model.Assessment;

import java.util.List;

public class GradeCalculator {

    // Prevent objects of this utility class from being created.
    private GradeCalculator() {
    }
    // 1. CALCULATE INDIVIDUAL COURSE PERCENTAGE

    public static double calculateCourseGrade(List<Assessment> assessments) {

        if (assessments == null || assessments.isEmpty()) {
            return Double.NaN;
        }

        double weightedScore = 0;
        double totalEnteredWeight = 0;

        for (Assessment assessment : assessments) {

            double score = assessment.getScore();
            double maxScore = assessment.getMaxScore();
            double weight = assessment.getWeight();

            if (maxScore <= 0 || weight <= 0 ||
                    score < 0 || score > maxScore) {
                throw new IllegalArgumentException(
                        "Invalid assessment score or weight."
                );
            }

            double percentage = (score / maxScore) * 100;

            weightedScore += percentage * weight;
            totalEnteredWeight += weight;
        }

        if (totalEnteredWeight == 0) {
            return Double.NaN;
        }

        return weightedScore / totalEnteredWeight;
    }


    // ==========================================
    // 2. CONVERT PERCENTAGE TO LETTER GRADE
    // ==========================================

    public static String getLetterGrade(double percentage) {

        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException(
                    "Percentage must be between 0 and 100."
            );
        }

        if (percentage >= 80) return "A";
        if (percentage >= 75) return "B+";
        if (percentage >= 70) return "B";
        if (percentage >= 65) return "C+";
        if (percentage >= 60) return "C";
        if (percentage >= 55) return "D+";
        if (percentage >= 50) return "D";

        return "F";
    }


    // ==========================================
    // 3. CONVERT PERCENTAGE TO GRADE POINT
    // ==========================================

    public static double getGradePoint(double percentage) {

        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException(
                    "Percentage must be between 0 and 100."
            );
        }

        if (percentage >= 80) return 4.00;
        if (percentage >= 75) return 3.50;
        if (percentage >= 70) return 3.00;
        if (percentage >= 65) return 2.50;
        if (percentage >= 60) return 2.00;
        if (percentage >= 55) return 1.50;
        if (percentage >= 50) return 1.00;

        return 0.00;
    }


    // 4. CALCULATE OVERALL STUDENT GPA

    public static double calculateGPA(
            List<Double> gradePoints,
            List<Double> creditHours) {

        if (gradePoints == null || creditHours == null ||
                gradePoints.isEmpty() ||
                gradePoints.size() != creditHours.size()) {
            return Double.NaN;
        }

        double totalQualityPoints = 0;
        double totalCredits = 0;

        for (int i = 0; i < gradePoints.size(); i++) {

            double gradePoint = gradePoints.get(i);
            double credits = creditHours.get(i);

            if (gradePoint < 0 || gradePoint > 4 || credits <= 0) {
                throw new IllegalArgumentException(
                        "Invalid grade point or credit hours."
                );
            }

            totalQualityPoints += gradePoint * credits;
            totalCredits += credits;
        }

        return totalQualityPoints / totalCredits;
    }
}
