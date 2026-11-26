import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Week 1 - Activity 5 prototype: Restaurant Order System.
 * The waiter adds items, sends the order to the kitchen, the kitchen
 * finishes it (simulated with a Swing Timer) and then the customer pays.
 */
public class RestaurantOrderPrototype extends JFrame {

    private static final String[] MENU_ITEMS = {"Chapati", "Beans", "Pilau", "Chips", "Tea", "Soda"};
    private static final int[] MENU_PRICES = {20, 50, 150, 100, 30, 60};

    private JLabel statusLabel;
    private JLabel totalLabel;
    private JTextArea eventLog;
    private DefaultListModel<String> orderListModel;

    private JComboBox<String> menuBox;
    private JSpinner quantitySpinner;
    private JButton addItemButton;
    private JButton sendToKitchenButton;
    private JButton payButton;
    private JButton clearButton;

    private int orderTotal = 0;
    private int orderNumber = 1;
    private Timer kitchenTimer;

    public RestaurantOrderPrototype() {
        setTitle("Restaurant Order System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ===== Status (NORTH) =====
        statusLabel = new JLabel("Order #1 - Status: TAKING ORDER");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        add(statusLabel, BorderLayout.NORTH);

        // ===== Order list + log (CENTER) =====
        orderListModel = new DefaultListModel<>();
        JList<String> orderList = new JList<>(orderListModel);
        JScrollPane orderScroll = new JScrollPane(orderList);
        orderScroll.setBorder(BorderFactory.createTitledBorder("Current Order"));

        eventLog = new JTextArea(8, 30);
        eventLog.setEditable(false);
        JScrollPane logScroll = new JScrollPane(eventLog);
        logScroll.setBorder(BorderFactory.createTitledBorder("Event Log"));

        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        centerPanel.add(orderScroll);
        centerPanel.add(logScroll);
        add(centerPanel, BorderLayout.CENTER);

        // ===== Controls (SOUTH) =====
        String[] menuDisplay = new String[MENU_ITEMS.length];
        for (int i = 0; i < MENU_ITEMS.length; i++) {
            menuDisplay[i] = MENU_ITEMS[i] + " - KSh " + MENU_PRICES[i];
        }
        menuBox = new JComboBox<>(menuDisplay);
        quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));

        addItemButton = new JButton("Add Item");
        sendToKitchenButton = new JButton("Send to Kitchen");
        payButton = new JButton("Pay (M-Pesa / Cash)");
        clearButton = new JButton("Clear Order");
        payButton.setEnabled(false);

        totalLabel = new JLabel("Total: KSh 0");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel menuRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        menuRow.add(new JLabel("Item:"));
        menuRow.add(menuBox);
        menuRow.add(new JLabel("Qty:"));
        menuRow.add(quantitySpinner);
        menuRow.add(addItemButton);

        JPanel actionRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actionRow.add(sendToKitchenButton);
        actionRow.add(payButton);
        actionRow.add(clearButton);
        actionRow.add(totalLabel);

        JPanel southPanel = new JPanel(new GridLayout(2, 1));
        southPanel.add(menuRow);
        southPanel.add(actionRow);
        add(southPanel, BorderLayout.SOUTH);

        // ===== EVENT HANDLERS =====

        // Handler 1: ItemAdded
        addItemButton.addActionListener(e -> {
            int index = menuBox.getSelectedIndex();
            int qty = (Integer) quantitySpinner.getValue();
            int lineTotal = MENU_PRICES[index] * qty;

            orderListModel.addElement(qty + " x " + MENU_ITEMS[index] + "  = KSh " + lineTotal);
            orderTotal += lineTotal;
            totalLabel.setText("Total: KSh " + orderTotal);
            logEvent("ItemAdded: " + qty + " x " + MENU_ITEMS[index]);
        });

        // Handler 2: OrderPlaced
        sendToKitchenButton.addActionListener(e -> {
            if (orderListModel.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Add at least one item first.",
                        "Empty Order", JOptionPane.WARNING_MESSAGE);
                logEvent("OrderPlaced rejected: order is empty");
                return;
            }
            setStatus("IN KITCHEN");
            logEvent("OrderPlaced: order #" + orderNumber + " sent to kitchen");

            // Lock the order while it is being cooked
            addItemButton.setEnabled(false);
            sendToKitchenButton.setEnabled(false);
            clearButton.setEnabled(false);

            // Swing Timer fires on the EDT, so the GUI never freezes while "cooking"
            kitchenTimer = new Timer(4000, ev -> onOrderReady());
            kitchenTimer.setRepeats(false);
            kitchenTimer.start();
        });

        // Handler 3: PaymentReceived
        payButton.addActionListener(e -> {
            String[] options = {"M-Pesa", "Cash"};
            int choice = JOptionPane.showOptionDialog(this,
                    "Amount due: KSh " + orderTotal + "\nChoose payment method:",
                    "Payment", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                    null, options, options[0]);
            if (choice < 0) {
                logEvent("Payment cancelled");
                return;
            }
            logEvent("PaymentReceived: KSh " + orderTotal + " via " + options[choice]
                    + " for order #" + orderNumber);
            orderNumber++;
            resetOrder();
        });

        // Handler 4: OrderCleared
        clearButton.addActionListener(e -> {
            logEvent("OrderCleared: order #" + orderNumber + " cancelled");
            resetOrder();
        });

        setSize(560, 520);
        setLocationRelativeTo(null);
        logEvent("System ready");
    }

    // Handler 5: OrderReady (triggered by the kitchen timer event)
    private void onOrderReady() {
        setStatus("READY - waiting for payment");
        logEvent("OrderReady: order #" + orderNumber + " is ready to serve");
        payButton.setEnabled(true);
    }

    private void resetOrder() {
        if (kitchenTimer != null) {
            kitchenTimer.stop();
        }
        orderListModel.clear();
        orderTotal = 0;
        totalLabel.setText("Total: KSh 0");
        addItemButton.setEnabled(true);
        sendToKitchenButton.setEnabled(true);
        clearButton.setEnabled(true);
        payButton.setEnabled(false);
        setStatus("TAKING ORDER");
    }

    private void setStatus(String status) {
        statusLabel.setText("Order #" + orderNumber + " - Status: " + status);
    }

    private void logEvent(String event) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        eventLog.append("[" + time + "] " + event + "\n");
        eventLog.setCaretPosition(eventLog.getDocument().getLength());
    }

    public static void main(String[] args) {
        // Start the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new RestaurantOrderPrototype().setVisible(true);
        });
    }
}
