import javax.swing.*;
import java.awt.*;

// ============================================================
// BOXLAYOUT DEMO
// ============================================================
// The guide lists BoxLayout as the 4th main layout manager but
// doesn't give a demo, so I made my own. BoxLayout stacks
// components in ONE direction (Y_AXIS = top to bottom,
// X_AXIS = left to right). Unlike GridLayout, each component
// keeps its own size instead of all cells being equal.
// ============================================================
public class BoxLayoutDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("BoxLayout Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 350);
            frame.setLocationRelativeTo(null);

            // Vertical stack (Y_AXIS)
            JPanel vertical = new JPanel();
            vertical.setLayout(new BoxLayout(vertical, BoxLayout.Y_AXIS));
            vertical.setBorder(BorderFactory.createTitledBorder("Y_AXIS (vertical)"));

            String[] steps = {"Step 1: Register", "Step 2: Pay Fees", "Step 3: Book Units"};
            for (String step : steps) {
                JButton btn = new JButton(step);
                btn.setAlignmentX(Component.CENTER_ALIGNMENT);
                vertical.add(btn);
                vertical.add(Box.createVerticalStrut(10)); // 10px gap between buttons
            }

            // Horizontal row (X_AXIS) with glue pushing the buttons to the right
            JPanel horizontal = new JPanel();
            horizontal.setLayout(new BoxLayout(horizontal, BoxLayout.X_AXIS));
            horizontal.setBorder(BorderFactory.createTitledBorder("X_AXIS (horizontal)"));
            horizontal.add(new JLabel("Ready to continue?"));
            horizontal.add(Box.createHorizontalGlue()); // invisible "spring" that fills space
            horizontal.add(new JButton("Back"));
            horizontal.add(Box.createHorizontalStrut(5));
            horizontal.add(new JButton("Next"));

            frame.setLayout(new BorderLayout(10, 10));
            frame.add(vertical, BorderLayout.CENTER);
            frame.add(horizontal, BorderLayout.SOUTH);

            frame.setVisible(true);
        });
    }
}
