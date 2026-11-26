# Bug Fix Documentation

## Bug 1: Blocking the EDT
- **Symptom:** When I clicked "Process" the whole window froze for 5 seconds. I couldn't move it, and the button stayed looking pressed.
- **Cause:** `Thread.sleep(5000)` was running inside the ActionListener, which runs on the Event Dispatch Thread (EDT). While the EDT is sleeping it can't repaint the window or handle any other events.
- **Fix:** Run the long operation in a background thread, then update the UI on the EDT.
- **Code Change:** Inside the ActionListener I set the label to "Processing..." and disabled the button, then wrapped the `Thread.sleep(5000)` in `new Thread(() -> { ... }).start()`. After the sleep, I used `SwingUtilities.invokeLater(() -> { ... })` to set the label to "Done!" and enable the button again. Now the window stays responsive while it processes.

## Bug 2: Missing Listener
- **Symptom:** Clicking "Increment" did nothing; the count stayed at 0.
- **Cause:** No ActionListener was registered on the button, so nothing was listening for the click event.
- **Fix:** Added an ActionListener to the increment button.
- **Code Change:** Added `incrementButton.addActionListener(e -> { count++; countLabel.setText("Count: " + count); });` before adding the components to the frame.

## Bug 3: Wrong Thread
- **Symptom:** The clock updated, but Swing is not thread-safe, so updating the label from another thread can cause random glitches, wrong text or crashes. Clicking "Start Clock" many times also started many threads.
- **Cause:** `timeLabel.setText(...)` was called directly from the background thread instead of the EDT.
- **Fix:** Used `SwingUtilities.invokeLater()` for the GUI update.
- **Code Change:** The background thread now builds the time string and calls `SwingUtilities.invokeLater(() -> timeLabel.setText(now));`. I also made `running` `volatile` so both threads see the same value, and disabled the Start button after the first click so only one clock thread runs.

## Bug 4: Memory Leak
- **Symptom:** After "Remove All" the buttons disappear from the screen, but memory use keeps growing, and new buttons continue numbering from the old count (e.g. "Button 5" instead of "Button 0").
- **Cause:** `buttonPanel.removeAll()` only removes the buttons from the UI. The `createdButtons` list still holds references to them, so the garbage collector can't free them.
- **Fix:** Clear the list when removing the buttons.
- **Code Change:** Added `createdButtons.clear();` inside the "Remove All" ActionListener right after `buttonPanel.removeAll();`. Now numbering restarts from "Button 0", which proves the list is empty.
