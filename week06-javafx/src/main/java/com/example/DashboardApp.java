package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

// Activity 5 Capstone: a dashboard for a small online grocery
// (I changed it from the guide's "SaaS" example to something local)
public class DashboardApp extends Application {

    private Label pageTitle;

    @Override
    public void start(Stage primaryStage) {
        // 1. TOP BAR
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(15));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #2c3e50;");

        Label title = new Label("Mama Mboga Online — Seller Dashboard");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Arial", 20));
        topBar.getChildren().add(title);

        // 2. SIDEBAR
        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(15));
        sidebar.setPrefWidth(200);
        sidebar.setStyle("-fx-background-color: #ecf0f1;");

        Button overviewBtn = new Button("Overview");
        Button ordersBtn = new Button("Orders");
        Button settingsBtn = new Button("Settings");
        Button logoutBtn = new Button("Logout");
        for (Button b : new Button[]{overviewBtn, ordersBtn, settingsBtn, logoutBtn}) {
            b.setMaxWidth(Double.MAX_VALUE);
            b.setAlignment(Pos.CENTER_LEFT);
        }
        sidebar.getChildren().addAll(overviewBtn, ordersBtn, settingsBtn, logoutBtn);

        // 3. CENTER CONTENT
        VBox centerContent = new VBox(20);
        centerContent.setPadding(new Insets(30));

        Label welcome = new Label("Welcome back, Patience!");
        welcome.setFont(Font.font("Arial", 24));

        pageTitle = new Label("Overview — this week");
        pageTitle.setTextFill(Color.GRAY);

        HBox cards = new HBox(20);
        cards.getChildren().addAll(
                createCard("Sales (KSh)", "12,450", "#e74c3c"),
                createCard("Customers", "204", "#3498db"),
                createCard("Orders", "342", "#2ecc71")
        );

        centerContent.getChildren().addAll(welcome, pageTitle, cards);

        // Simple event handlers for the sidebar (Week 4 skills in JavaFX)
        overviewBtn.setOnAction(e -> pageTitle.setText("Overview — this week"));
        ordersBtn.setOnAction(e -> pageTitle.setText("Orders — 342 this week, 12 pending delivery"));
        settingsBtn.setOnAction(e -> pageTitle.setText("Settings — coming soon"));
        logoutBtn.setOnAction(e -> primaryStage.close());

        // 4. ASSEMBLE
        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setLeft(sidebar);
        root.setCenter(centerContent);

        Scene scene = new Scene(root, 800, 600);
        primaryStage.setTitle("Dashboard");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createCard(String title, String value, String color) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setPrefWidth(180);
        card.setStyle("-fx-background-color: " + color + "; -fx-background-radius: 10;");

        Label titleLbl = new Label(title);
        titleLbl.setTextFill(Color.WHITE);

        Label valueLbl = new Label(value);
        valueLbl.setTextFill(Color.WHITE);
        valueLbl.setFont(Font.font("Arial", 28));

        card.getChildren().addAll(titleLbl, valueLbl);
        return card;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
