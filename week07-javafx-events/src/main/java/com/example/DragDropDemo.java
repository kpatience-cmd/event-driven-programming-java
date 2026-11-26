package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

// Activity 3: Drag and drop — like moving a task card to "Done" on Trello
public class DragDropDemo extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. Create the Drag Source (The Item to move)
        Label itemToDrag = new Label("Week 7 Assignment");
        itemToDrag.setStyle("-fx-background-color: #f39c12; -fx-padding: 10; "
                + "-fx-font-size: 16px; -fx-text-fill: white;");

        // 2. Create the Drop Target (The Zone)
        Rectangle dropZone = new Rectangle(200, 100);
        dropZone.setFill(Color.LIGHTGRAY);
        dropZone.setStroke(Color.GRAY);
        dropZone.setStrokeWidth(2);

        // I put a "DONE" label on top of the rectangle using a StackPane
        Label zoneTitle = new Label("DONE");
        zoneTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #555;");
        zoneTitle.setMouseTransparent(true); // so drag events still reach the rectangle
        StackPane zone = new StackPane(dropZone, zoneTitle);

        Label dropLabel = new Label("Drop Here!");

        // Container for the drop zone
        VBox dropContainer = new VBox(10, zone, dropLabel);
        dropContainer.setStyle("-fx-alignment: center;");

        // ---- DRAG DETECTED (Source) ----
        itemToDrag.setOnDragDetected(event -> {
            Dragboard db = itemToDrag.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putString(itemToDrag.getText());
            db.setContent(content);
            event.consume();
        });

        // ---- DRAG OVER (Target) ----
        // Tells JavaFX that this node accepts dragged items
        dropZone.setOnDragOver(event -> {
            if (event.getGestureSource() != dropZone && event.getDragboard().hasString()) {
                event.acceptTransferModes(TransferMode.MOVE);
            }
            event.consume();
        });

        // ---- DRAG ENTERED (Visual Feedback) ----
        dropZone.setOnDragEntered(event -> {
            if (event.getGestureSource() != dropZone && event.getDragboard().hasString()) {
                dropZone.setFill(Color.LIGHTGREEN); // Change color when hovering
            }
        });

        // ---- DRAG EXITED (Reset Visual Feedback) ----
        dropZone.setOnDragExited(event -> {
            dropZone.setFill(Color.LIGHTGRAY); // Reset color
        });

        // ---- DRAG DROPPED (Target) ----
        dropZone.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            boolean success = false;
            if (db.hasString()) {
                // Handle the drop!
                dropLabel.setText("Dropped: " + db.getString());
                itemToDrag.setDisable(true); // Disable the item after drop
                itemToDrag.setText(db.getString() + " ✔");
                success = true;
            }
            event.setDropCompleted(success);
            event.consume();
        });

        VBox root = new VBox(30, itemToDrag, dropContainer);
        root.setStyle("-fx-padding: 30; -fx-alignment: center;");

        Scene scene = new Scene(root, 400, 300);
        primaryStage.setTitle("Drag and Drop Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
