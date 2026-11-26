package com.university;

import javafx.collections.FXCollections;  // Utility for lists
import javafx.collections.ObservableList; // Observable list interface
import javafx.concurrent.Task;            // The Task class for background threads
import javafx.fxml.FXML;                  // The FXML annotation
import javafx.scene.control.*;            // Imports all UI controls (Button, Label, TextField, TableView)

import java.sql.Connection;               // Connection interface
import java.sql.PreparedStatement;        // PreparedStatement for SQL
import java.sql.SQLIntegrityConstraintViolationException;

public class StudentController {

    // The @FXML annotation connects these variables to the fx:id in the FXML file
    @FXML private TextField regField;                      // The reg number input field
    @FXML private TextField firstNameField;                // The first name input field
    @FXML private TextField lastNameField;                 // The last name input field
    @FXML private TableView<Student> studentTable;         // The table displaying students
    @FXML private TableColumn<Student, String> colReg;     // Table column for Reg Number
    @FXML private TableColumn<Student, String> colFirst;   // Table column for First Name
    @FXML private TableColumn<Student, String> colLast;    // Table column for Last Name
    @FXML private TableColumn<Student, String> colEmail;   // Table column for Email (added)
    @FXML private Label statusLabel;                       // The status message label
    @FXML private Button saveButton;                       // The save button
    @FXML private Button deleteButton;                     // The delete button (added)

    // This list holds the data that the TableView displays
    private final ObservableList<Student> studentList = FXCollections.observableArrayList();

    // The initialize() method is automatically called when the FXML loads
    @FXML
    public void initialize() {
        // 1. Connect the TableColumns to the Student properties (Week 8 skill)
        colReg.setCellValueFactory(cellData -> cellData.getValue().regNumberProperty());
        colFirst.setCellValueFactory(cellData -> cellData.getValue().firstNameProperty());
        colLast.setCellValueFactory(cellData -> cellData.getValue().lastNameProperty());
        colEmail.setCellValueFactory(cellData -> cellData.getValue().emailProperty());

        // 2. Tell the TableView to use our studentList
        studentTable.setItems(studentList);

        // 3. Disable the Save button if the text fields are empty (Week 8 Binding)
        saveButton.disableProperty().bind(
                regField.textProperty().isEmpty()                 // If reg field is empty
                        .or(firstNameField.textProperty().isEmpty())  // OR first name is empty
                        .or(lastNameField.textProperty().isEmpty())   // OR last name is empty
        );

        // Delete is only enabled when a row is selected (another binding)
        deleteButton.disableProperty().bind(
                studentTable.getSelectionModel().selectedItemProperty().isNull()
        );

        // 4. Load the initial data from the database
        loadStudents();
    }

    // This method is triggered when the user clicks "Save Student"
    @FXML
    private void handleSaveStudent() {
        // Get the text the user typed into the fields (trim removes extra spaces)
        String reg = regField.getText().trim().toUpperCase();
        String fName = firstNameField.getText().trim();
        String lName = lastNameField.getText().trim();

        // Create a Background Task to save the data (Producer-Consumer Pattern)
        Task<Void> saveTask = new Task<>() {
            @Override
            protected Void call() throws Exception {
                // The SQL query to insert a new student
                String sql = "INSERT INTO students (registration_number, first_name, last_name, email) "
                        + "VALUES (?, ?, ?, ?)";

                // Connect and execute
                try (Connection conn = DatabaseUtil.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, reg);                          // Replace 1st ? with reg
                    stmt.setString(2, fName);                        // Replace 2nd ? with first name
                    stmt.setString(3, lName);                        // Replace 3rd ? with last name
                    stmt.setString(4, reg + "@university.edu");      // Generate a fake email
                    stmt.executeUpdate();                            // Execute the insert
                }
                return null;
            }
        };

        // When the background task succeeds, update the UI
        saveTask.setOnSucceeded(e -> {
            showStatus("Student " + reg + " saved successfully!", false);
            regField.clear();
            firstNameField.clear();
            lastNameField.clear();
            loadStudents(); // Refresh the table to show the new student
        });

        // The guide didn't handle errors, so if MySQL isn't running or the
        // reg number already exists, nothing happens and the user isn't told.
        saveTask.setOnFailed(e -> {
            Throwable error = saveTask.getException();
            if (error instanceof SQLIntegrityConstraintViolationException) {
                showStatus("Reg number " + reg + " already exists.", true);
            } else {
                showStatus("Could not save: " + error.getMessage(), true);
            }
        });

        showStatus("Saving...", false);
        startInBackground(saveTask);
    }

    // Delete the selected student (added)
    @FXML
    private void handleDeleteStudent() {
        Student selected = studentTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete " + selected.getFirstName() + " " + selected.getLastName()
                        + " (" + selected.getRegNumber() + ")?",
                ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);
        if (confirm.showAndWait().orElse(ButtonType.NO) != ButtonType.YES) return;

        Task<Void> deleteTask = new Task<>() {
            @Override
            protected Void call() throws Exception {
                String sql = "DELETE FROM students WHERE student_id = ?";
                try (Connection conn = DatabaseUtil.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setInt(1, selected.idProperty().get());
                    stmt.executeUpdate();
                }
                return null;
            }
        };
        deleteTask.setOnSucceeded(e -> {
            showStatus("Deleted " + selected.getRegNumber(), false);
            loadStudents();
        });
        deleteTask.setOnFailed(e ->
                showStatus("Could not delete: " + deleteTask.getException().getMessage(), true));
        startInBackground(deleteTask);
    }

    @FXML
    private void handleRefresh() {
        loadStudents();
    }

    // Method to load students from the database
    private void loadStudents() {
        // Create our custom background task
        LoadStudentsTask task = new LoadStudentsTask();

        // When the task finishes, update the UI
        task.setOnSucceeded(e -> {
            // Get the list returned by the task and put it in our TableView
            studentList.setAll(task.getValue());
            showStatus("Loaded " + studentList.size() + " students from database.", false);
        });

        task.setOnFailed(e -> showStatus(
                "Database not connected. Check MySQL and the password in DatabaseUtil.", true));

        // Start the task on a new background thread
        startInBackground(task);
    }

    private void showStatus(String message, boolean isError) {
        statusLabel.setText(message);
        statusLabel.setStyle(isError ? "-fx-text-fill: red;" : "-fx-text-fill: blue;");
    }

    // Daemon thread so the program can close even if a task is still running
    private void startInBackground(Task<?> task) {
        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }
}
