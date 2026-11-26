package com.university;

import javafx.concurrent.Task;           // For counting students in the background
import javafx.fxml.FXML;                 // FXML annotation
import javafx.fxml.FXMLLoader;           // Loads FXML files
import javafx.scene.Parent;              // Root node
import javafx.scene.control.Label;       // Label control
import javafx.scene.layout.StackPane;    // StackPane layout
import javafx.scene.layout.VBox;

import java.io.IOException;              // For IO errors
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MainController {

    // This connects to the StackPane in MainView.fxml
    @FXML private StackPane centerPane;

    // Show the dashboard as soon as the app opens (in the guide the centre
    // area was empty until you clicked a button)
    @FXML
    public void initialize() {
        showDashboard();
    }

    // Triggered when the Dashboard button is clicked
    @FXML
    private void showDashboard() {
        Label welcome = new Label("Welcome to the University Dashboard!");
        welcome.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label countLabel = new Label("Counting students...");
        countLabel.setStyle("-fx-font-size: 16px;");

        VBox dashboard = new VBox(15, welcome, countLabel);
        centerPane.getChildren().setAll(dashboard);

        // Count the students in the background so the UI doesn't wait for MySQL
        Task<Integer> countTask = new Task<>() {
            @Override
            protected Integer call() throws Exception {
                try (Connection conn = DatabaseUtil.getConnection();
                     PreparedStatement stmt = conn.prepareStatement("SELECT COUNT(*) FROM students");
                     ResultSet rs = stmt.executeQuery()) {
                    rs.next();
                    return rs.getInt(1);
                }
            }
        };
        countTask.setOnSucceeded(e -> countLabel.setText("Total students: " + countTask.getValue()));
        countTask.setOnFailed(e -> countLabel.setText("Database not connected (check DatabaseUtil)"));

        Thread thread = new Thread(countTask);
        thread.setDaemon(true);
        thread.start();
    }

    // Triggered when the Students button is clicked
    @FXML
    private void showStudents() {
        try {
            // Load the StudentView.fxml file
            Parent studentView = FXMLLoader.load(getClass().getResource("StudentView.fxml"));
            // Replace the center content with the StudentView
            centerPane.getChildren().setAll(studentView);
        } catch (IOException e) {
            // Print an error if the file isn't found
            e.printStackTrace();
        }
    }
}
