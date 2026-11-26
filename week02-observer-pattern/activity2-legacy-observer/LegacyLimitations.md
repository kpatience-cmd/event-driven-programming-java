# Limitations of java.util.Observer and java.util.Observable

When I compiled this activity with `javac -Xlint:deprecation`, the compiler warned me that `Observer` and `Observable` have been deprecated since Java 9. After building it, I can see why.

## Limitation 1: Single Inheritance

**Explain:** Why is it a problem that Observable is a CLASS, not an INTERFACE?

**Your answer:** Because `Observable` is a class, `LegacyWeatherData` has to *extend* it. Java only allows a class to extend one other class, so once you extend `Observable` you can't extend anything else. For example, if I wanted my weather data class to also extend a `Sensor` base class or a Swing component like `JPanel`, I couldn't. You also can't make an existing class observable without changing its parent. If `Observable` were an interface, any class could implement it and still extend whatever it wants, like the `Subject` interface we made in Activity 1.

## Limitation 2: Cannot Change the Notification Order

**Explain:** In what order are observers notified? Can you control this?

**Your answer:** The documentation says the order is unspecified. In practice the default implementation notifies the most recently added observer first, but you're not supposed to depend on that and there is no method to change it. The observer list is private inside `Observable`, so you can't reorder it or give one observer priority. In my own `WeatherData` I control the list myself, so I know exactly what order things happen in.

## Limitation 3: setChanged() is Confusing

**Explain:** Why must you call setChanged() before notifyObservers()?

**Your answer:** `notifyObservers()` only notifies anyone if the object has been marked as "changed". `setChanged()` sets that flag and `notifyObservers()` clears it again afterwards. If you forget to call `setChanged()`, nothing happens: there is no error or warning, the observers just never get updated. That makes bugs very hard to find. Also, `setChanged()` is `protected`, so only the subclass can call it, which is another reason you're forced to use inheritance.

## Limitation 4: Pull Model by Default

**Explain:** How does the observer get the data? Is this efficient?

**Your answer:** In this example, `notifyObservers()` is called with no data, so each observer only receives a reference to the `Observable` and an `Object arg` that is `null`. The observer then has to check the type with `instanceof`, cast it to `LegacyWeatherData`, and call `getTemperature()` and `getHumidity()` to *pull* the values out. That's extra code, extra method calls and an unsafe cast in every observer. You can pass data using the `arg` parameter, but it's just an `Object`, so you still have to cast it and there's no type checking. The push model in Activity 1 (`update(temperature, humidity, pressure)`) is simpler and type-safe.

## Limitation 5: Deprecated Since Java 9

**Explain:** Why did Java deprecate these classes?

**Your answer:** Because of all the problems above. The model is too limited: it forces inheritance, it doesn't say what order observers are notified in, `setChanged()` is easy to forget, it passes data as a plain `Object`, it isn't safe to use from multiple threads, and it can't be extended much. Java's documentation recommends using `java.beans.PropertyChangeListener` (Activity 4) or the `java.util.concurrent` classes instead. Writing your own small Subject/Observer interfaces is also easy and gives you full control.
