# Activity 4: What I Observed

## FreezeDemo (bad practice)
When I clicked **Freeze the UI**, the whole window locked up for about 5 seconds. I couldn't drag or resize it, and clicking the button again did nothing. The button also stayed looking "pressed" the whole time.

Something interesting: the label never showed **"Working..."**. It went straight from "Ready" to "Done!". This is because `status.setText("Working...")` only changes the text; the EDT is the one that actually repaints the screen. Since the EDT was stuck in `Thread.sleep(5000)`, it never got the chance to repaint until the sleep finished, and by then the text was already "Done!".

## FixedDemo (good practice)
When I clicked **Do Long Operation**, the label changed to **"Working..."** straight away and the button greyed out. During the 5 seconds I could still move and resize the window normally. After 5 seconds the label changed to "Done!" and the button became clickable again.

This works because the `Thread.sleep(5000)` now runs on a separate background thread, so the EDT is free to keep handling events and repainting. The final label update is sent back to the EDT with `SwingUtilities.invokeLater()`, because Swing components should only be changed on the EDT.

## The Two Golden Rules
1. All GUI creation and updates must happen on the EDT.
2. Never do long operations on the EDT; do them on a background thread and send the result back with `invokeLater()`.
