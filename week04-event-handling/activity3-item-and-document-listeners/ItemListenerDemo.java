import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;

// Pizza order form from the guide. I changed the prices from
// dollars to Kenya shillings to make it more realistic for here.
public class ItemListenerDemo {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("ItemListener Demo — Pizza Order");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 500);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout(10, 10));

            // ---- Title ----
            JLabel title = new JLabel("Build Your Pizza", SwingConstants.CENTER);
            title.setFont(new Font("Arial", Font.BOLD, 20));
            frame.add(title, BorderLayout.NORTH);

            // ---- Main content ----
            JPanel content = new JPanel();
            content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
            content.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

            // Size radio buttons
            JLabel sizeLabel = new JLabel("Size:");
            sizeLabel.setFont(new Font("Arial", Font.BOLD, 14));
            content.add(sizeLabel);

            JRadioButton small = new JRadioButton("Small (KSh 500)");
            JRadioButton medium = new JRadioButton("Medium (KSh 800)");
            JRadioButton large = new JRadioButton("Large (KSh 1,100)");
            small.setSelected(true);

            ButtonGroup sizeGroup = new ButtonGroup();
            sizeGroup.add(small);
            sizeGroup.add(medium);
            sizeGroup.add(large);

            content.add(small);
            content.add(medium);
            content.add(large);
            content.add(Box.createVerticalStrut(15));

            // Toppings checkboxes
            JLabel toppingsLabel = new JLabel("Toppings:");
            toppingsLabel.setFont(new Font("Arial", Font.BOLD, 14));
            content.add(toppingsLabel);

            JCheckBox cheese = new JCheckBox("Extra Cheese (KSh 150)");
            JCheckBox pepperoni = new JCheckBox("Pepperoni (KSh 200)");
            JCheckBox mushrooms = new JCheckBox("Mushrooms (KSh 100)");
            JCheckBox olives = new JCheckBox("Olives (KSh 80)");

            content.add(cheese);
            content.add(pepperoni);
            content.add(mushrooms);
            content.add(olives);

            frame.add(content, BorderLayout.CENTER);

            // ---- Total display ----
            JLabel totalLabel = new JLabel("Total: KSh 500", SwingConstants.CENTER);
            totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
            totalLabel.setForeground(new Color(0, 100, 0));
            totalLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
            frame.add(totalLabel, BorderLayout.SOUTH);

            // ---- THE ITEM LISTENER ----
            // This listener updates the total price whenever any
            // checkbox or radio button changes.
            java.awt.event.ItemListener priceUpdater = e -> {
                // A radio button fires twice when switching (one DESELECTED,
                // one SELECTED). Ignoring the DESELECTED event for radio
                // buttons means the total is only calculated once.
                if (e.getStateChange() == ItemEvent.DESELECTED
                        && e.getSource() instanceof JRadioButton) {
                    return;
                }

                int total = 0;

                // Add size price
                if (small.isSelected()) total += 500;
                if (medium.isSelected()) total += 800;
                if (large.isSelected()) total += 1100;

                // Add topping prices
                if (cheese.isSelected()) total += 150;
                if (pepperoni.isSelected()) total += 200;
                if (mushrooms.isSelected()) total += 100;
                if (olives.isSelected()) total += 80;

                totalLabel.setText(String.format("Total: KSh %,d", total));
            };

            // Register the listener with every component
            small.addItemListener(priceUpdater);
            medium.addItemListener(priceUpdater);
            large.addItemListener(priceUpdater);
            cheese.addItemListener(priceUpdater);
            pepperoni.addItemListener(priceUpdater);
            mushrooms.addItemListener(priceUpdater);
            olives.addItemListener(priceUpdater);

            frame.setVisible(true);
        });
    }
}
