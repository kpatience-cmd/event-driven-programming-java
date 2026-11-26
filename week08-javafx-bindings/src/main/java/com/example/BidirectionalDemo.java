package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.converter.NumberStringConverter;

// Activity 4: two-way binding between a slider and a text field
public class BidirectionalDemo extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label instruction = new Label("Drag the slider or type a number:");

        Slider slider = new Slider(0, 100, 50);
        slider.setShowTickLabels(true);
        slider.setShowTickMarks(true);
        slider.setMajorTickUnit(25);

        TextField ageField = new TextField("50");

        VBox root = new VBox(20, instruction, slider, ageField);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        // ---- BIDIRECTIONAL BINDING ----
        // We need a converter because the Slider is a Double and the TextField is a String.
        // I used the pattern "0" so the field shows whole numbers (e.g. 37)
        // instead of long decimals like 37.398 while dragging.
        ageField.textProperty().bindBidirectional(
                slider.valueProperty(),
                new NumberStringConverter("0")
        );

        Scene scene = new Scene(root, 400, 220);
        primaryStage.setTitle("Bidirectional Binding");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
