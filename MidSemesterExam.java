public class MidSemesterExam extends Assessment {

    public MidSemesterExam(double score, double maxScore, double weight) {
        super(score, maxScore, weight);
    }

    @Override
    public String getAssessmentType() {
        return "Mid-Semester Exam";
    }
}