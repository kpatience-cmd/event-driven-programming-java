package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

// Activity 4: Controller for login.fxml
public class LoginController {

    // The @FXML annotation injects the UI component from the FXML file
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;

    // Extra label I added in Scene Builder (fx:id="messageLabel") so the
    // result shows in the window and not only in the terminal
    @FXML private Label messageLabel;

    @FXML
    private void handleLoginButtonAction() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("Error: Fields cannot be empty.");
            showMessage("Please enter username and password", "red");
            return;
        }

        System.out.println("Attempting login for: " + username);

        // In a real app, you would check the database here
        if (username.equals("admin") && password.equals("password123")) {
            System.out.println("Login Successful!");
            showMessage("Welcome, " + username + "!", "green");
            usernameField.setText("");
            passwordField.setText("");
        } else {
            System.out.println("Login Failed!");
            showMessage("Wrong username or password", "red");
            passwordField.setText("");
        }
    }

    private void showMessage(String text, String color) {
        messageLabel.setText(text);
        messageLabel.setStyle("-fx-text-fill: " + color + ";");
    }
}
