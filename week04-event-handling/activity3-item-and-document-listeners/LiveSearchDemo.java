import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

// Live search from the guide. Instead of fruits I used some
// Kenyan counties, like a county dropdown on a registration form.
public class LiveSearchDemo {

    private static final String[] COUNTIES = {
        "Bomet", "Bungoma", "Embu", "Kajiado", "Kakamega",
        "Kiambu", "Kilifi", "Kisumu", "Machakos", "Meru",
        "Mombasa", "Murang'a", "Nairobi", "Nakuru", "Nyeri",
        "Uasin Gishu"
    };

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Live Search Demo — Kenyan Counties");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 500);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout(10, 10));

            JTextField searchField = new JTextField();
            searchField.setFont(new Font("Arial", Font.PLAIN, 16));
            searchField.setBorder(BorderFactory.createTitledBorder("Search county"));
            frame.add(searchField, BorderLayout.NORTH);

            DefaultListModel<String> listModel = new DefaultListModel<>();
            for (String county : COUNTIES) {
                listModel.addElement(county);
            }

            JList<String> resultList = new JList<>(listModel);
            resultList.setFont(new Font("Arial", Font.PLAIN, 14));
            frame.add(new JScrollPane(resultList), BorderLayout.CENTER);

            JLabel countLabel = new JLabel(COUNTIES.length + " results");
            countLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            frame.add(countLabel, BorderLayout.SOUTH);

            // Live search: filter the list as the user types
            searchField.getDocument().addDocumentListener(new DocumentListener() {
                @Override
                public void insertUpdate(DocumentEvent e) { filter(); }

                @Override
                public void removeUpdate(DocumentEvent e) { filter(); }

                @Override
                public void changedUpdate(DocumentEvent e) { }

                private void filter() {
                    String query = searchField.getText().toLowerCase();
                    listModel.clear();
                    for (String county : COUNTIES) {
                        if (county.toLowerCase().contains(query)) {
                            listModel.addElement(county);
                        }
                    }
                    countLabel.setText(listModel.size() + " results");
                }
            });

            frame.setVisible(true);
        });
    }
}
