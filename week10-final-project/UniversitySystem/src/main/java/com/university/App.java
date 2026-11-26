package com.university;

import javafx.application.Application;  // The core JavaFX Application class
import javafx.fxml.FXMLLoader;          // For loading the FXML
import javafx.scene.Parent;             // The root node of the scene
import javafx.scene.Scene;              // The scene container
import javafx.stage.Stage;              // The window

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executors;               // For creating the scheduler
import java.util.concurrent.ScheduledExecutorService; // The scheduler interface
import java.util.concurrent.TimeUnit;                // Time units for scheduling

public class App extends Application {

    private ScheduledExecutorService scheduler;

    @Override
    public void start(Stage primaryStage) throws Exception {
        // 1. Load the FXML file
        Parent root = FXMLLoader.load(getClass().getResource("MainView.fxml"));

        // 2. Set up the Scene and Stage
        primaryStage.setTitle("University Management System");
        primaryStage.setScene(new Scene(root, 800, 600));
        primaryStage.show();

        // 3. LO3: Schedule a background task to run every 5 seconds
        // Create a scheduler with 1 thread. I made the thread a daemon thread:
        // in the guide's version the scheduler thread is a normal thread, so the
        // program would keep running (and printing the heartbeat) even after
        // the window is closed.
        scheduler = Executors.newScheduledThreadPool(1, runnable -> {
            Thread t = new Thread(runnable, "heartbeat");
            t.setDaemon(true);
            return t;
        });

        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm:ss");

        // Define a task that runs automatically
        Runnable heartbeat = () -> {
            // Print to the console every 5 seconds (simulating a background check)
            System.out.println("System Heartbeat: Checking for updates at "
                    + LocalTime.now().format(timeFormat));
            // If you wanted to update the UI, you would use Platform.runLater()
            // Platform.runLater(() -> statusLabel.setText("Heartbeat check..."));
        };

        // Schedule the task: run after 0 seconds, then every 5 seconds
        scheduler.scheduleAtFixedRate(heartbeat, 0, 5, TimeUnit.SECONDS);
    }

    // Called by JavaFX when the window is closed — stop the scheduler cleanly
    @Override
    public void stop() {
        if (scheduler != null) {
            scheduler.shutdownNow();
        }
        System.out.println("Scheduler stopped. Goodbye!");
    }

    public static void main(String[] args) {
        launch(args); // Launch the application
    }
}
