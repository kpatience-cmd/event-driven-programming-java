import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentTableDemo {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Student Database — JTable");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(700, 500);
            frame.setLocationRelativeTo(null);

            // ---- Column names ----
            String[] columns = {"ID", "Name", "Age", "Grade", "GPA"};

            // ---- Row data ----
            Object[][] data = {
                {101, "Wanjiru Kamau", 20, "A", 3.85},
                {102, "Brian Otieno", 22, "B", 3.20},
                {103, "Achieng Odhiambo", 19, "A-", 3.70},
                {104, "Kevin Mutua", 21, "B+", 3.40},
                {105, "Mercy Chebet", 23, "C", 2.50},
                {106, "Faith Njeri", 20, "A", 3.95}
            };

            // ---- Create the Table Model ----
            DefaultTableModel model = new DefaultTableModel(data, columns) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    // Only allow editing Name and Grade columns
                    return column == 1 || column == 3;
                }
            };

            // ---- Create the JTable ----
            JTable table = new JTable(model);

            // Customize appearance
            table.setRowHeight(25);
            table.setFont(new Font("Arial", Font.PLAIN, 14));
            table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
            table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

            // Custom renderer for the GPA column (index 4) — below 3.0 shows in red
            table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(
                        JTable table, Object value, boolean isSelected,
                        boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(
                            table, value, isSelected, hasFocus, row, column);
                    if (!isSelected && value instanceof Double) {
                        double gpa = (Double) value;
                        if (gpa < 3.0) {
                            c.setForeground(Color.RED);
                        } else {
                            c.setForeground(Color.BLACK);
                        }
                    }
                    return c;
                }
            });

            // ---- Buttons panel ----
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
            JButton addButton = new JButton("Add Student");
            JButton deleteButton = new JButton("Delete Selected");
            JButton clearButton = new JButton("Clear All");

            // ---- Event Handlers ----

            // Add Student: opens a dialog to enter data
            addButton.addActionListener(e -> {
                String name = JOptionPane.showInputDialog(frame, "Enter student name:");
                if (name == null || name.trim().isEmpty()) return;

                String ageStr = JOptionPane.showInputDialog(frame, "Enter age:");
                if (ageStr == null) return;

                String grade = JOptionPane.showInputDialog(frame, "Enter grade (e.g., A, B+):");
                if (grade == null) return;

                String gpaStr = JOptionPane.showInputDialog(frame, "Enter GPA:");
                if (gpaStr == null) return;

                try {
                    // Use one more than the last ID, so deleting a row doesn't
                    // give two students the same ID (getRowCount() + 101 could)
                    int newId = 101;
                    if (model.getRowCount() > 0) {
                        newId = (Integer) model.getValueAt(model.getRowCount() - 1, 0) + 1;
                    }
                    int age = Integer.parseInt(ageStr.trim());
                    double gpa = Double.parseDouble(gpaStr.trim());
                    model.addRow(new Object[]{newId, name.trim(), age, grade.trim(), gpa});
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Age and GPA must be numbers",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            // Delete Selected
            deleteButton.addActionListener(e -> {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(frame,
                            "Please select a row to delete",
                            "No Selection", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int confirm = JOptionPane.showConfirmDialog(frame,
                        "Delete selected student?", "Confirm",
                        JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    model.removeRow(selectedRow);
                }
            });

            // Clear All
            clearButton.addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(frame,
                        "Clear ALL students?", "Confirm",
                        JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    model.setRowCount(0);
                }
            });

            buttonPanel.add(addButton);
            buttonPanel.add(deleteButton);
            buttonPanel.add(clearButton);

            // ---- Layout ----
            frame.add(new JScrollPane(table), BorderLayout.CENTER);
            frame.add(buttonPanel, BorderLayout.SOUTH);

            frame.setVisible(true);
        });
    }
}
