
package app.controller;

import app.model.Assessment;
import app.model.Course;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import app.util.GradeCalculator;
import javafx.scene.control.Label;



public class CourseController {

    @FXML private TableView<Assessment> assessmentTable;

    @FXML private TableColumn<Assessment, String> assessmentNameColumn;
    @FXML private TableColumn<Assessment, String> assessmentTypeColumn;
    @FXML private TableColumn<Assessment, Double> scoreColumn;
    @FXML private TableColumn<Assessment, Double> maxScoreColumn;
    @FXML private TableColumn<Assessment, Double> weightColumn;

    @FXML private Label courseNameLabel;
    @FXML private Label coursePercentageLabel;

    private Runnable onGradeChanged;

    private Course course;

    private ObservableList<Assessment> assessmentRows =
            FXCollections.observableArrayList();

    @FXML
    private void initialize() {

        assessmentNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("assessmentName")
        );

        assessmentTypeColumn.setCellValueFactory(
                new PropertyValueFactory<>("assessmentType")
        );

        scoreColumn.setCellValueFactory(
                new PropertyValueFactory<>("score")
        );

        maxScoreColumn.setCellValueFactory(
                new PropertyValueFactory<>("maxScore")
        );

        weightColumn.setCellValueFactory(
                new PropertyValueFactory<>("weight")
        );

        assessmentTable.setItems(assessmentRows);
    }

    public void setOnGradeChanged(Runnable onGradeChanged) {
        this.onGradeChanged = onGradeChanged;
    }

    public void setCourse(Course course) {
        this.course = course;

        courseNameLabel.setText(course.getCourseName());
        assessmentRows.setAll(course.getAssessments());
        updateGradeLabel();
    }

    public void refreshAssessments() {
        assessmentRows.setAll(course.getAssessments());
        updateGradeLabel();

        if (onGradeChanged != null) {
            onGradeChanged.run();   // tells MainController to recalculate the GPA
        }
    }

    private void updateGradeLabel() {
        double grade = GradeCalculator.calculateCourseGrade(course.getAssessments());

        if (Double.isNaN(grade)) {
            grade = 0;   // no assessments yet
        }

        coursePercentageLabel.setText(String.format("%.2f%%", grade));
    }
    @FXML
    private void openAddAssessmentWindow() throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/AddAssessment.fxml")
        );

        Parent root = loader.load();

        AddAssessmentController controller = loader.getController();

        controller.setCourse(course);
        controller.setCourseController(this);

        Stage stage = new Stage();
        stage.setTitle("Add Assessment");
        stage.setScene(new Scene(root));
        stage.show();
    }
}
