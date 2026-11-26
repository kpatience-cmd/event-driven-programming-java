package com.example;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Activity 3: one-way binding — the label follows the text field
public class UnidirectionalDemo extends Application {

    @Override
    public void start(Stage primaryStage) {
        TextField nameField = new TextField();
        nameField.setPromptText("Type your name here...");

        Label greetingLabel = new Label("Hello, Guest");
        Label lengthLabel = new Label();

        VBox root = new VBox(20, nameField, greetingLabel, lengthLabel);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        // ---- UNIDIRECTIONAL BINDING ----
        // As the TextField changes, the Label updates automatically.
        // With the guide's version the label showed just ", welcome!" at the
        // start (because the field is empty), so "Hello, Guest" was never seen.
        // Bindings.when() shows "Hello, Guest" until something is typed.
        greetingLabel.textProperty().bind(
                Bindings.when(nameField.textProperty().isEmpty())
                        .then("Hello, Guest")
                        .otherwise(nameField.textProperty().concat(", welcome!"))
        );

        // A second binding: live character count, no listener needed
        lengthLabel.textProperty().bind(
                nameField.textProperty().length().asString("Characters typed: %d")
        );

        Scene scene = new Scene(root, 400, 200);
        primaryStage.setTitle("Unidirectional Binding");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
