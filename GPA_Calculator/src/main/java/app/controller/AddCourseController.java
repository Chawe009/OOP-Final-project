
package app.controller;

import app.model.Course;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddCourseController {

    @FXML private TextField courseNameField;
    @FXML private TextField courseCodeField;
    @FXML private TextField creditsField;

    private MainController mainController;

    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }

    @FXML
    private void addCourse() {

        String courseName = courseNameField.getText().trim();
        String courseCode = courseCodeField.getText().trim();
        String creditsText = creditsField.getText().trim();

        if (courseName.isEmpty() || courseCode.isEmpty() ||
                creditsText.isEmpty()) {

            showAlert("Please fill in all fields.");
            return;
        }

        try {
            int credits = Integer.parseInt(creditsText);

            if (credits <= 0) {
                showAlert("Credits must be greater than zero.");
                return;
            }

            Course course = new Course(
                    courseCode, courseName, credits
            );

            if (mainController != null) {
                mainController.addCourseToDashboard(course);
            }

            closeWindow();

        } catch (NumberFormatException e) {
            showAlert("Please enter a valid number for credits.");
        }
    }

    @FXML
    private void cancel() {
        closeWindow();
    }

    @FXML
    private void closeWindow() {
        Stage stage = (Stage) courseNameField
                .getScene().getWindow();
        stage.close();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Invalid Course Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
