# University Management System (Final Project)

A JavaFX + MySQL desktop app built using event-driven architecture.

## Setup

1. Open MySQL Workbench and run `database/university_db.sql` (creates `university_db` with the `programs` and `students` tables and 3 sample students).
2. Open `src/main/java/com/university/DatabaseUtil.java` and change `your_password` to your MySQL root password.
3. From this folder run:

```
mvn clean javafx:run
```

## How it meets the Week 10 outcomes

| Outcome | Where |
|---|---|
| LO1 Event-driven architecture | View (FXML) → Controller → `DatabaseUtil` → MySQL are kept separate |
| LO2 Producer-consumer | Save, delete and load all run in background `Task`s (`LoadStudentsTask`, save/delete tasks in `StudentController`) so the UI never freezes |
| LO3 Scheduled tasks | `App.java` uses a `ScheduledExecutorService` heartbeat every 5 seconds (stopped in `stop()` when the window closes) |
| LO4 Communication through events | Button events, `setOnSucceeded` / `setOnFailed` task events, bindings (Save/Delete only enabled when valid), and view switching in `MainController` |

## Features
- Dashboard with total number of students (loaded in the background)
- Add students (Save button disabled until all fields are filled)
- Delete the selected student (with confirmation)
- Refresh button
- Clear error messages if MySQL is not running or a reg number already exists
