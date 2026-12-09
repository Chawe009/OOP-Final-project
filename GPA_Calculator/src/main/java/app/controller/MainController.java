package app.controller;

import app.model.Course;
import app.model.Semester;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;
import app.util.GradeCalculator;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;

import java.util.ArrayList;
import java.util.List;

import java.io.IOException;

public class MainController {

    @FXML
    private TabPane courseTabPane;

    @FXML private Label gpaValueLabel;
    @FXML private ProgressIndicator gpaProgressIndicator;

    private final Semester semester =
            new Semester("Current Semester");

    public void addCourseToDashboard(Course course) {

        try {

            // Load the reusable course interface
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/CourseView.fxml")
            );



            Parent courseView = loader.load();

            // Get the controller belonging to CourseView.fxml
            CourseController controller = loader.getController();

            // Give that controller the course data
            controller.setCourse(course);
            controller.setCourse(course);
            controller.setOnGradeChanged(this::updateGpa);

            // Create a new tab
            Tab courseTab = new Tab(course.getCourseName());

            // Put the course interface inside the tab
            courseTab.setContent(courseView);

            // Add the course to our semester
            semester.addCourse(course);

            // Display the new tab
            courseTabPane.getTabs().add(courseTab);
            updateGpa();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void openAddCourseWindow() throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/AddCourse.fxml")
        );

        Parent root = loader.load();

        AddCourseController controller = loader.getController();
        controller.setMainController(this);

        Stage stage = new Stage();
        stage.setTitle("Add Course");
        stage.setScene(new Scene(root));
        stage.show();
    }
    @FXML
    private void initialize() {
        updateGpa();   // starts at 0.00 instead of the placeholder text
    }

    private void updateGpa() {
        List<Double> gradePoints = new ArrayList<>();
        List<Double> creditHours = new ArrayList<>();

        for (Course course : semester.getCourses()) {
            double percentage =
                    GradeCalculator.calculateCourseGrade(course.getAssessments());

            if (Double.isNaN(percentage)) {
                continue;   // skip courses with no assessments yet
            }

            gradePoints.add(GradeCalculator.getGradePoint(percentage));
            creditHours.add((double) course.getCredits());
        }

        double gpa = GradeCalculator.calculateGPA(gradePoints, creditHours);

        if (Double.isNaN(gpa)) {
            gpa = 0;
        }

        gpaValueLabel.setText(String.format("%.2f", gpa));
        gpaProgressIndicator.setProgress(gpa / 4.0);   // 4.0 is your max grade point
    }
}
