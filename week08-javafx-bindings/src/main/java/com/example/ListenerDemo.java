package com.example;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

// Activity 2: InvalidationListener vs ChangeListener (console only, no window)
public class ListenerDemo extends Application {

    @Override
    public void start(Stage primaryStage) {
        Person person = new Person();

        // 1. InvalidationListener (Fires when the property becomes "invalid")
        person.nameProperty().addListener((observable) -> {
            System.out.println("1. [InvalidationListener] Name was changed!");
        });

        // 2. ChangeListener (Provides old and new values)
        person.nameProperty().addListener((observable, oldValue, newValue) -> {
            System.out.println("2. [ChangeListener] Name changed from '"
                    + oldValue + "' to '" + newValue + "'");
        });

        // Same idea on the age property
        person.ageProperty().addListener((observable, oldValue, newValue) -> {
            System.out.println("   [ChangeListener] Age changed from " + oldValue + " to " + newValue);
        });

        // Trigger the changes
        System.out.println("--- Setting name to Wanjiru ---");
        person.setName("Wanjiru");

        System.out.println("\n--- Setting name to Brian ---");
        person.setName("Brian");

        System.out.println("\n--- Setting name to Brian (same value) ---");
        person.setName("Brian"); // Neither listener fires here!

        System.out.println("\n--- Setting age to 21 ---");
        person.setAge(21);

        // No window is shown in this demo, so JavaFX would keep running
        // forever after the prints. Platform.exit() ends the program properly.
        Platform.exit();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
