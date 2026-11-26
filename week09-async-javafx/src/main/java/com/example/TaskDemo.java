package com.example;

import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Activity 2: the fix — do the slow work in a Task on a background thread
public class TaskDemo extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label statusLabel = new Label("Ready");
        Button startButton = new Button("Start Background Task");

        startButton.setOnAction(e -> {
            statusLabel.setText("Processing...");
            // NOTE: the guide uses startButton.setEnabled(false), but that is the
            // Swing method. JavaFX buttons don't have setEnabled(), so it doesn't
            // compile. In JavaFX it is setDisable(true).
            startButton.setDisable(true); // Prevent double-clicking

            // 1. Create a Background Task
            Task<Void> task = new Task<>() {
                @Override
                protected Void call() throws Exception {
                    // THIS RUNS IN THE BACKGROUND (Off the UI Thread)
                    System.out.println("Task running on: " + Thread.currentThread().getName());
                    Thread.sleep(5000);
                    return null;
                }
            };

            // 2. What to do when the task succeeds
            // setOnSucceeded already runs on the JavaFX Application Thread,
            // so it is safe to update the UI directly here.
            // The println below shows which thread it runs on: it should print
            // "JavaFX Application Thread", so Platform.runLater() isn't needed.
            task.setOnSucceeded(event -> {
                System.out.println("onSucceeded running on: " + Thread.currentThread().getName());
                statusLabel.setText("Task Complete!");
                startButton.setDisable(false);
            });

            // 3. Start the task on a new Thread
            Thread thread = new Thread(task);
            thread.setDaemon(true); // so closing the window also stops the thread
            thread.start();
        });

        VBox root = new VBox(20, startButton, statusLabel);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        Scene scene = new Scene(root, 400, 200);
        primaryStage.setTitle("Task Demo - The Fix");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
