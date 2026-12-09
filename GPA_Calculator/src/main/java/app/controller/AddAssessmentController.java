
package app.controller;

import app.model.Assessment;
import app.model.Course;
import app.model.Quiz;
import app.model.Project;
import app.model.MidSemesterExam;
import app.model.FinalExam;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddAssessmentController {

    @FXML private TextField assessmentNameField;
    @FXML private ComboBox<String> assessmentTypeComboBox;
    @FXML private TextField scoreField;
    @FXML private TextField maxScoreField;
    @FXML private TextField weightField;

    private Course course;
    private CourseController courseController;

    public void setCourse(Course course) {
        this.course = course;
    }

    public void setCourseController(CourseController courseController) {
        this.courseController = courseController;
    }

    @FXML
    private void initialize() {
        assessmentTypeComboBox.getItems().addAll(
                "Quiz",
                "Project",
                "Midsemester Exam",
                "Final Exam"
        );
    }

    @FXML
    private void addAssessment() {

        if (course == null) {
            showAlert("No course was selected.");
            return;
        }

        String assessmentName = assessmentNameField.getText().trim();
        String selectedType = assessmentTypeComboBox.getValue();

        String scoreText = scoreField.getText().trim();
        String maxScoreText = maxScoreField.getText().trim();
        String weightText = weightField.getText().trim();

        if (assessmentName.isEmpty() || selectedType == null ||
                scoreText.isEmpty() || maxScoreText.isEmpty() ||
                weightText.isEmpty()) {

            showAlert("Please complete all fields.");
            return;
        }

        try {
            double score = Double.parseDouble(scoreText);
            double maxScore = Double.parseDouble(maxScoreText);
            double weight = Double.parseDouble(weightText);

            if (maxScore <= 0 || weight <= 0 ||
                    score < 0 || score > maxScore || weight > 100) {

                showAlert("Please enter valid assessment values.");
                return;
            }

            Assessment assessment;

            switch (selectedType) {

                case "Quiz":
                    assessment = new Quiz(
                            assessmentName, score, maxScore, weight
                    );
                    break;

                case "Project":
                    assessment = new Project(
                            assessmentName, score, maxScore, weight
                    );
                    break;

                case "Midsemester Exam":
                    assessment = new MidSemesterExam(
                            assessmentName, score, maxScore, weight
                    );
                    break;

                case "Final Exam":
                    assessment = new FinalExam(
                            assessmentName, score, maxScore, weight
                    );
                    break;

                default:
                    showAlert("Invalid assessment type.");
                    return;
            }

            course.addAssessment(assessment);

            if (courseController != null) {
                courseController.refreshAssessments();
            }

            closeWindow();

        } catch (NumberFormatException e) {
            showAlert("Please enter valid numbers for the assessment.");
        }
    }

    @FXML
    private void cancel() {
        closeWindow();
    }

    private void closeWindow() {
        Stage stage = (Stage) assessmentNameField
                .getScene().getWindow();
        stage.close();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Invalid Assessment Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
