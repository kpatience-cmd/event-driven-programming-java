# Comparison of Event Notification Mechanisms in Java

| Feature | Custom Observer | java.util.Observer | PropertyChangeListener | JavaFX Bindings |
|---------|-----------------|--------------------|------------------------|-----------------|
| **Push or Pull?** | Both possible (Activity 1 used push) | Pull | Push (carries old + new value) | Push |
| **Is it deprecated?** | No | Yes (Java 9+) | No | No |
| **Requires inheritance?** | No (interface) | Yes (must extend Observable) | No (uses PropertyChangeSupport) | No |
| **Thread-safe?** | Depends on how you write it | No | Yes, PropertyChangeSupport is safe to use from multiple threads | Must be updated on the JavaFX Application Thread |
| **Auto-generates boilerplate?** | No, you write the list and loop yourself | No | Yes, PropertyChangeSupport manages the listener list | Yes, properties and bindings are built in |
| **Best for...** | Custom systems / plain Java projects | Legacy code only | JavaBeans / Swing | JavaFX apps |
| **Can have multiple listeners?** | Yes | Yes | Yes | Yes |
| **Can be typed to send any data?** | Yes, you choose the parameters | No (just `Object`) | Partly, old/new values are `Object`, so you cast them | Yes (e.g. `IntegerProperty`, `StringProperty`) |
| **Recommended today?** | Yes | No | Only for JavaBeans / legacy Swing code | Yes |

## Which One Should You Use?

- For a **plain Java project with custom needs** → Custom Observer
- For a **JavaFX application** → JavaFX Bindings
- For **legacy code using JavaBeans** → PropertyChangeListener
- **Never** → java.util.Observer

## What I noticed from the demos

- In **Activity 1** (custom observer) I had to write the `Subject`/`Observer` interfaces, the `ArrayList` of observers and the loop in `notifyObservers()` myself. That's more code, but I control everything, including what data gets sent.
- In **Activity 2** (`java.util.Observer`) the compiler gave deprecation warnings, I had to extend `Observable`, remember `setChanged()`, and cast the data in the observer.
- In **Activity 4** (`PropertyChangeListener`) the `PropertyChangeSupport` helper did the listener list for me, and each event automatically included the property name plus the old and new value. The first change printed `null to Alice` because the name was `null` before.
- I didn't build a JavaFX demo this week because JavaFX needs the separate SDK. From the notes, bindings let one value update automatically when another changes, e.g. `label.textProperty().bind(...)`.
