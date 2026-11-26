package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

// Activity 2: Mouse and key events
public class MouseKeyDemo extends Application {

    private double x = 250;
    private double y = 200;
    private final double STEP = 15; // How far to move per key press

    @Override
    public void start(Stage primaryStage) {
        Pane root = new Pane();
        root.setStyle("-fx-background-color: #f4f4f4;");

        // The player character
        Circle player = new Circle(x, y, 20, Color.BLUE);

        // A text label to show mouse coordinates
        Text mouseCoords = new Text(10, 20, "Mouse Coordinates: X=0, Y=0");
        Text help = new Text(10, 390, "Arrow keys: move  |  Click: jump to mouse  |  C: change colour");

        root.getChildren().addAll(player, mouseCoords, help);

        // ---- MOUSE EVENTS ----
        // Track mouse movement over the whole pane
        // (rounded to whole numbers — the guide's version printed things like X=123.66666)
        root.setOnMouseMoved(e -> {
            mouseCoords.setText("Mouse Coordinates: X=" + (int) e.getX() + ", Y=" + (int) e.getY());
        });

        // Extra: clicking moves the circle to where you clicked
        root.setOnMouseClicked(e -> {
            x = Math.max(20, Math.min(e.getX(), 480));
            y = Math.max(20, Math.min(e.getY(), 380));
            player.setCenterX(x);
            player.setCenterY(y);
            root.requestFocus(); // so the arrow keys keep working after a click
        });

        // ---- KEY EVENTS ----
        // Note: Key events need focus. Setting the pane focusable allows it to listen.
        // (The guide has root.setFocusable(true), but that is the Swing name and
        //  doesn't compile in JavaFX. The JavaFX method is setFocusTraversable.)
        root.setFocusTraversable(true);
        root.setOnKeyPressed(e -> {
            KeyCode key = e.getCode();
            if (key == KeyCode.UP) y -= STEP;
            if (key == KeyCode.DOWN) y += STEP;
            if (key == KeyCode.LEFT) x -= STEP;
            if (key == KeyCode.RIGHT) x += STEP;

            // Extra: C changes the colour of the circle
            if (key == KeyCode.C) {
                player.setFill(player.getFill() == Color.BLUE ? Color.ORANGE : Color.BLUE);
            }

            // Keep the circle inside the window bounds
            x = Math.max(20, Math.min(x, 480));
            y = Math.max(20, Math.min(y, 380));

            player.setCenterX(x);
            player.setCenterY(y);
        });

        Scene scene = new Scene(root, 500, 400);

        // Ensure the pane gets focus as soon as the app starts
        primaryStage.setOnShown(e -> root.requestFocus());

        primaryStage.setTitle("Mouse and Key Events");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
