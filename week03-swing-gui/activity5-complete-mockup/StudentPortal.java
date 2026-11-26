import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

// ============================================================
// STUDENT PORTAL MOCKUP (static, no event handling yet)
// ============================================================
// Customised for Riara University. Changes I made from the
// guide's version:
//   - University name, student name and stats
//   - Added a menu bar (File / View / Help)
//   - Added a 4th stat card (Attendance)
//   - Notifications changed to match our semester
//   - Sidebar now has "Exam Card" and "Library" options
// Week 4 will add the listeners to make it interactive.
// ============================================================
public class StudentPortal {

    // Riara-style colours
    private static final Color HEADER_BLUE = new Color(0, 51, 102);
    private static final Color SIDEBAR_GREY = new Color(240, 240, 245);

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentPortal::createAndShow);
    }

    private static void createAndShow() {
        // ============================================================
        // 1. THE MAIN WINDOW
        // ============================================================
        JFrame frame = new JFrame("Riara University Student Portal");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(950, 620);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // Menu bar (customisation from Step 5.3)
        frame.setJMenuBar(createMenuBar());

        // ============================================================
        // 2. HEADER (NORTH) — BorderLayout inside
        // ============================================================
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_BLUE);
        header.setBorder(new EmptyBorder(10, 15, 10, 15));

        JLabel title = new JLabel("Riara University — Student Portal");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(200, 60, 60));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);

        header.add(title, BorderLayout.WEST);
        header.add(logoutButton, BorderLayout.EAST);
        frame.add(header, BorderLayout.NORTH);

        // ============================================================
        // 3. SIDEBAR (WEST) — GridLayout with 8 rows
        // ============================================================
        String[] menuItems = {
            "Dashboard", "My Units", "Results",
            "Fees", "Timetable", "Exam Card",
            "Library", "Messages"
        };

        JPanel sidebar = new JPanel(new GridLayout(menuItems.length, 1, 5, 5));
        sidebar.setPreferredSize(new Dimension(180, 0));
        sidebar.setBackground(SIDEBAR_GREY);
        sidebar.setBorder(new EmptyBorder(15, 10, 15, 10));

        for (String item : menuItems) {
            JButton btn = new JButton(item);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setBackground(Color.WHITE);
            btn.setFocusPainted(false);
            sidebar.add(btn);
        }
        frame.add(sidebar, BorderLayout.WEST);

        // ============================================================
        // 4. MAIN CONTENT AREA (CENTER) — BoxLayout (vertical)
        // ============================================================
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(20, 20, 20, 20));
        content.setBackground(Color.WHITE);

        // Welcome message
        JLabel welcome = new JLabel("Welcome back, Patience!");
        welcome.setFont(new Font("Arial", Font.BOLD, 22));
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(welcome);

        JLabel semester = new JLabel("Year 3, Semester 1  •  September – December 2026");
        semester.setFont(new Font("Arial", Font.PLAIN, 13));
        semester.setForeground(Color.GRAY);
        semester.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(semester);
        content.add(Box.createVerticalStrut(20));

        // ---- Stats Cards ----
        JPanel cardsPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        cardsPanel.setBackground(Color.WHITE);
        cardsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        cardsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardsPanel.add(createStatCard("GPA", "3.42", new Color(100, 180, 100)));
        cardsPanel.add(createStatCard("Units Done", "30 / 48", new Color(80, 140, 220)));
        cardsPanel.add(createStatCard("Fee Balance", "KSh 0", new Color(230, 150, 60)));
        cardsPanel.add(createStatCard("Attendance", "87%", new Color(150, 100, 200)));
        content.add(cardsPanel);
        content.add(Box.createVerticalStrut(30));

        // ---- Notifications Section ----
        JLabel notifTitle = new JLabel("Notifications");
        notifTitle.setFont(new Font("Arial", Font.BOLD, 16));
        notifTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(notifTitle);
        content.add(Box.createVerticalStrut(10));

        String[] notifications = {
            "• End of semester exams start on 1st December 2026",
            "• Download your exam card before sitting any paper",
            "• CAT 2 results for Event Programming have been posted",
            "• Fee balance must be cleared to access the exam card",
            "• Library books are due back by 28th November 2026"
        };

        for (String note : notifications) {
            JLabel noteLabel = new JLabel(note);
            noteLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            noteLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            content.add(noteLabel);
            content.add(Box.createVerticalStrut(5));
        }

        frame.add(content, BorderLayout.CENTER);

        // ============================================================
        // 5. STATUS BAR (SOUTH)
        // ============================================================
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(new Color(230, 230, 235));
        statusBar.setBorder(new EmptyBorder(5, 10, 5, 10));
        statusBar.add(new JLabel("Status: Logged in as student"), BorderLayout.WEST);
        statusBar.add(new JLabel("Last login: 25 Nov 2026"), BorderLayout.EAST);
        frame.add(statusBar, BorderLayout.SOUTH);

        // ============================================================
        // 6. SHOW IT!
        // ============================================================
        frame.setVisible(true);

        System.out.println("Mockup running on: "
                + Thread.currentThread().getName());
    }

    // Menu bar with File / View / Help (items don't do anything yet)
    private static JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        fileMenu.add(new JMenuItem("Print Transcript"));
        fileMenu.add(new JMenuItem("Download Exam Card"));
        fileMenu.addSeparator();
        fileMenu.add(new JMenuItem("Exit"));

        JMenu viewMenu = new JMenu("View");
        viewMenu.add(new JMenuItem("Dashboard"));
        viewMenu.add(new JMenuItem("Timetable"));

        JMenu helpMenu = new JMenu("Help");
        helpMenu.add(new JMenuItem("Contact ICT Support"));
        helpMenu.add(new JMenuItem("About"));

        menuBar.add(fileMenu);
        menuBar.add(viewMenu);
        menuBar.add(helpMenu);
        return menuBar;
    }

    // Helper method to create a stat card
    private static JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);
        card.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel valueLabel = new JLabel(value, SwingConstants.RIGHT);
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 22));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }
}
