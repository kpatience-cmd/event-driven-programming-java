package com.example;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Activity 1: Event Filters (capturing, top-down) vs Event Handlers (bubbling, bottom-up)
//
// NOTE: The guide uses MouseEvent.MOUSE_CLICKED. With that, step 3 never
// prints, because a Button (like all JavaFX controls) consumes the mouse
// events that reach it, so the click never bubbles back up to the VBox.
// A Button fires an ActionEvent when it is clicked, and ActionEvents are NOT
// consumed, so using ActionEvent.ACTION shows all three steps in order.
public class EventPropagationDemo extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label logLabel = new Label("Click the button...");
        Button btn = new Button("Click Me!");

        // Instead of commenting/uncommenting e.consume() and re-running,
        // I added a checkbox to turn it on and off while the app is running
        CheckBox blockBox = new CheckBox("Filter consumes the click (e.consume())");

        VBox root = new VBox(20, logLabel, btn, blockBox);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        // 1. EVENT FILTER (Capturing Phase - Top Down)
        // This fires BEFORE the event reaches the button
        root.addEventFilter(ActionEvent.ACTION, e -> {
            if (e.getTarget() != btn) return; // the checkbox fires ActionEvents too, ignore those
            System.out.println("1. [FILTER] Root intercepted the click!");
            if (blockBox.isSelected()) {
                e.consume(); // stops the event here — the button never sees it
                logLabel.setText("Click was blocked by the filter!");
                System.out.println("   ...and consumed it, so nothing else runs.");
            }
        });

        // 2. EVENT HANDLER ON ROOT (Bubbling Phase - Bottom Up)
        // This fires AFTER the button handles the event, as it bubbles up
        root.addEventHandler(ActionEvent.ACTION, e -> {
            if (e.getTarget() != btn) return;
            System.out.println("3. [HANDLER] Root saw the click bubbling up!");
        });

        // 3. EVENT HANDLER ON BUTTON (Bubbling Phase - Target)
        btn.setOnAction(e -> {
            System.out.println("2. [HANDLER] Button was clicked!");
            logLabel.setText("Button was clicked!");
        });

        Scene scene = new Scene(root, 400, 300);
        primaryStage.setTitle("Event Propagation");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
