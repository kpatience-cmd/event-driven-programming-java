package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

// Activity 4: firing and listening for a custom event
public class CustomEventDemo extends Application {

    @Override
    public void start(Stage primaryStage) {
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");

        Button loginBtn = new Button("Login");
        Label statusLabel = new Label("Please log in.");

        // A login history list. It has its own listener for the same event,
        // to show that one event can have more than one listener
        // (same idea as the Observer pattern in Week 2).
        ListView<String> historyList = new ListView<>();
        historyList.setPrefHeight(120);

        VBox root = new VBox(15, usernameField, loginBtn, statusLabel, new Label("Login history:"), historyList);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        // ---- FIRING THE CUSTOM EVENT ----
        loginBtn.setOnAction(e -> {
            String username = usernameField.getText().trim();
            if (!username.isEmpty()) {
                // Fire the custom event on the root node!
                root.fireEvent(new LoginSuccessEvent(username));
            } else {
                statusLabel.setText("Username cannot be empty.");
            }
        });

        // Pressing Enter in the text field does the same as clicking Login
        usernameField.setOnAction(e -> loginBtn.fire());

        // ---- LISTENER 1 FOR THE CUSTOM EVENT ----
        root.addEventHandler(LoginSuccessEvent.LOGIN_SUCCESS, event -> {
            // This handler is completely decoupled from the button logic!
            System.out.println("Custom Event Received! User logged in: " + event.getUsername());
            statusLabel.setText("Welcome back, " + event.getUsername() + "!");

            // Example of another action triggered by the event
            usernameField.clear();
        });

        // ---- LISTENER 2 FOR THE SAME EVENT ----
        // The button doesn't know this listener exists
        root.addEventHandler(LoginSuccessEvent.LOGIN_SUCCESS, event -> {
            String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            historyList.getItems().add(0, time + "  —  " + event.getUsername());
        });

        Scene scene = new Scene(root, 400, 400);
        primaryStage.setTitle("Custom Event Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
