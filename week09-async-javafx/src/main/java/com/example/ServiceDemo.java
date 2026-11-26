package com.example;

import javafx.application.Application;
import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

// Activity 4 Capstone: a Service that can be started, cancelled and restarted
public class ServiceDemo extends Application {

    // 1. Create a Service that can be restarted
    private class DataSyncService extends Service<String> {
        @Override
        protected Task<String> createTask() {
            return new Task<>() {
                @Override
                protected String call() throws Exception {
                    // Simulate a long download/query
                    for (int i = 0; i <= 10; i++) {
                        if (isCancelled()) break; // Allow cancellation
                        Thread.sleep(500);
                    }
                    String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
                    return "Data Synced Successfully! (last sync " + time + ")";
                }
            };
        }
    }

    @Override
    public void start(Stage primaryStage) {
        Label statusLabel = new Label("Ready");

        // Indeterminate progress spinner (infinite loading circle)
        ProgressIndicator spinner = new ProgressIndicator();
        spinner.setVisible(false);

        Button syncBtn = new Button("Sync Data");
        Button cancelBtn = new Button("Cancel");
        cancelBtn.setDisable(true);

        DataSyncService service = new DataSyncService();

        // Instead of showing/hiding the spinner and enabling/disabling the
        // buttons in every handler (the guide repeats this 3 times), I bound
        // them to the service's "running" property, so they always match.
        spinner.visibleProperty().bind(service.runningProperty());
        syncBtn.disableProperty().bind(service.runningProperty());
        cancelBtn.disableProperty().bind(service.runningProperty().not());

        syncBtn.setOnAction(e -> {
            service.restart(); // Starts or restarts the service
            statusLabel.setText("Syncing...");
        });

        cancelBtn.setOnAction(e -> {
            service.cancel(); // Abort the task
            statusLabel.setText("Sync Cancelled.");
        });

        // Handle Success
        service.setOnSucceeded(e -> statusLabel.setText(service.getValue())); // Get returned result

        // Handle Failure
        service.setOnFailed(e ->
                statusLabel.setText("Sync Failed: " + service.getException().getMessage()));

        HBox buttons = new HBox(10, syncBtn, cancelBtn);
        buttons.setStyle("-fx-alignment: center;");
        VBox root = new VBox(20, buttons, spinner, statusLabel);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-alignment: center;");

        Scene scene = new Scene(root, 400, 250);
        primaryStage.setTitle("Service Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
