# Event-Driven Programming in Java

My journey learning Event-Driven Programming in Java, one folder per week.

## week01-intro-to-edp – Introduction to Event-Driven Programming

| Activity | What's inside |
|---|---|
| activity3-procedural-vs-eventdriven | `ProceduralCalculator.java` (console) and `EventDrivenCalculator.java` (Swing GUI) |
| activity4-bug-fix-challenge | Four fixed programs (`Bug1`–`Bug4`) and `BugFixes.md` explaining each fix |
| activity5-system-design | `SystemDesign.md` and `RestaurantOrderPrototype.java`, a restaurant order system |

### How to run

Each program is a single file. From inside its folder:

```
javac FileName.java
java FileName
```

Requires the JDK (I used Temurin JDK 25). Swing is included with the JDK.

## week02-observer-pattern – The Observer Pattern

| Activity | What's inside |
|---|---|
| activity1-weather-station | Weather station built with my own `Subject`/`Observer` interfaces and three displays. Run `WeatherStationMain` |
| activity2-legacy-observer | The deprecated `java.util.Observer`/`Observable` version and `LegacyLimitations.md`. Run `LegacyMain` |
| activity3-custom-observer | `TightlyCoupledSystem` (before) refactored into the Observer pattern (after). Run `RefactoredMain` |
| activity4-comparison | `PropertyChangeDemo` and `Comparison.md` comparing four notification mechanisms |

For the multi-file activities, compile everything in the folder with `javac *.java`, then run the main class.

## week03-swing-gui – Building GUIs with Swing

| Activity | What's inside |
|---|---|
| activity1-first-window | `FirstWindow`, my first JFrame (prints the EDT thread name) |
| activity2-basic-components | `ComponentShowcase` with labels, text fields, checkboxes, radio buttons, combo box, text area and buttons |
| activity3-layout-managers | Flow, Border, Grid and Box layout demos, plus `CombinedLayoutDemo` (app shell) |
| activity4-edt-rule | `FreezeDemo` (blocks the EDT) vs `FixedDemo` (background thread), plus `EDT_Observations.md` |
| activity5-complete-mockup | `StudentPortal`, a static Riara University student portal mockup |

## week04-event-handling – Event Handling in Swing

| Activity | What's inside |
|---|---|
| activity1-actionlistener-basics | `FirstButton`, my first button with an ActionListener |
| activity2-listener-techniques | `ListenerDemo` (named class, anonymous class, lambda, method reference) and `EventSourceDemo` (one shared listener + `getSource()`) |
| activity3-item-and-document-listeners | `ItemListenerDemo` (pizza order in KSh), `DocumentListenerDemo` (live character count), `LiveSearchDemo` (filter Kenyan counties as you type) |
| activity4-counter-app | `CounterApp` with min/max limits and keyboard shortcuts (↑ ↓ R) |
| activity5-interactive-form | `RegistrationForm` NetBeans project (designed in the GUI builder) with validation, Clear and Exit confirmation |
| activity7-mouse-and-key | `DrawingApp` (MouseListener/MouseMotionListener) and `KeyboardMover` (KeyListener) |

## week05-advanced-swing – Advanced Swing Components

| Activity | What's inside |
|---|---|
| activity1-jlist-renderer | `ContactListDemo`, a JList with a custom renderer (green/orange/grey status dots) |
| activity2-jtable | `StudentTableDemo`, an editable student table with Add/Delete/Clear and GPA below 3.0 in red |
| activity3-jtree-tabs | `FileExplorerDemo` with a JTree, JTabbedPane and JSplitPane |
| activity4-menus-dialogs | `MiniEditor`, a text editor with menus, toolbar, open/save file choosers and live word count |
| activity5-capstone-file-manager | `FileManager`, which browses real folders with a tree and table, toolbar, menu and status bar |

## week06-javafx – Introduction to JavaFX (Maven project)

| File | What it is |
|---|---|
| `App.java` | Activity 1: first JavaFX window (Stage → Scene → Nodes) with a click counter |
| `LayoutDemo.java` | Activity 2: HBox, VBox, GridPane and BorderPane |
| `login.fxml` + `LoginController.java` + `FXMLApp.java` | Activities 3–4: login screen designed in Scene Builder and wired to a controller (admin / password123) |
| `DashboardApp.java` | Activity 5: capstone dashboard for an online grocery seller |

Run from inside `week06-javafx`:

```
mvn clean javafx:run
mvn clean javafx:run -Djavafx.mainClass=com.example.LayoutDemo
mvn clean javafx:run -Djavafx.mainClass=com.example.FXMLApp
mvn clean javafx:run -Djavafx.mainClass=com.example.DashboardApp
```

## week07-javafx-events – Event Handling in JavaFX (Maven project)

| File | What it is |
|---|---|
| `EventPropagationDemo.java` | Activity 1: event filter (capturing) vs event handler (bubbling) using the button's ActionEvent, with a checkbox to switch `e.consume()` on/off |
| `MouseKeyDemo.java` | Activity 2: mouse coordinates, arrow keys move the circle, click to jump, C to change colour |
| `DragDropDemo.java` | Activity 3: drag the assignment card into the DONE zone |
| `LoginSuccessEvent.java` + `CustomEventDemo.java` | Activity 4: custom event with two separate listeners (welcome message + login history) |

Run from inside `week07-javafx-events`:

```
mvn clean javafx:run
mvn clean javafx:run -Djavafx.mainClass=com.example.MouseKeyDemo
mvn clean javafx:run -Djavafx.mainClass=com.example.DragDropDemo
mvn clean javafx:run -Djavafx.mainClass=com.example.CustomEventDemo
```

## week08-javafx-bindings – Properties and Bindings (Maven project)

| File | What it is |
|---|---|
| `Person.java` | Activity 1: model class using `StringProperty` / `IntegerProperty` |
| `ListenerDemo.java` | Activity 2: InvalidationListener vs ChangeListener (prints to the console) |
| `UnidirectionalDemo.java` | Activity 3: label bound to a text field, plus a live character count |
| `BidirectionalDemo.java` | Activity 4: slider and text field bound both ways |
| `ReactiveFormApp.java` | Activity 5: registration form where Submit is only enabled when the form is valid |

Run from inside `week08-javafx-bindings`:

```
mvn clean javafx:run
mvn clean javafx:run -Djavafx.mainClass=com.example.ListenerDemo
mvn clean javafx:run -Djavafx.mainClass=com.example.UnidirectionalDemo
mvn clean javafx:run -Djavafx.mainClass=com.example.BidirectionalDemo
```

## week09-async-javafx – Asynchronous Programming in JavaFX (Maven project)

| File | What it is |
|---|---|
| `FreezeDemo.java` | Activity 1: `Thread.sleep()` on the JavaFX Application Thread freezes the window |
| `TaskDemo.java` | Activity 2: the same work moved into a `Task` on a background thread |
| `ProgressDemo.java` | Activity 3: progress bar and message bound to the task's progress |
| `ServiceDemo.java` | Activity 4: a `Service` that can be started, cancelled and restarted |

Note: the guide uses `setEnabled(false)` on buttons, which is a Swing method and does not compile in JavaFX. I used `setDisable(true)` instead.

Run from inside `week09-async-javafx`:

```
mvn clean javafx:run
mvn clean javafx:run -Djavafx.mainClass=com.example.FreezeDemo
mvn clean javafx:run -Djavafx.mainClass=com.example.TaskDemo
mvn clean javafx:run -Djavafx.mainClass=com.example.ProgressDemo
```

## week10-final-project – University Management System (JavaFX + MySQL)

Final project in `week10-final-project/UniversitySystem`. See its own README for setup (run the SQL script, set the MySQL password in `DatabaseUtil.java`, then `mvn clean javafx:run`).
