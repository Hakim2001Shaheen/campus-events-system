import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Swing window for the Campus Events and Workshop Management System.
 * The program waits for a button click and then runs the matching handler.
 */
public class EventGUI extends JFrame {

    private static final String NO_CATEGORY = "Select Category";

    private final EventManager manager = new EventManager();

    private final JTextField idField = new JTextField(25);
    private final JTextField nameField = new JTextField(25);
    private final JComboBox<String> categoryBox = new JComboBox<>();
    private final JTextField venueField = new JTextField(25);
    private final JTextField capacityField = new JTextField(25);
    private final JComboBox<String> statusBox = new JComboBox<>(Event.STATUSES);

    private final JButton addButton = new JButton("Add Event");
    private final JButton searchButton = new JButton("Search Event");
    private final JButton reportButton = new JButton("Show Report");

    private final JTextArea reportArea = new JTextArea();

    public EventGUI() {
        super("Campus Events and Workshop Management System");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Campus Events and Workshop Management System",
                SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));

        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(title, BorderLayout.NORTH);
        content.add(createDetailsPanel(), BorderLayout.CENTER);
        content.add(createActionsPanel(), BorderLayout.EAST);
        content.add(createReportPanel(), BorderLayout.SOUTH);
        setContentPane(content);

        // Each button is connected to the method that handles its click.
        addButton.addActionListener(e -> handleAddEvent());
        searchButton.addActionListener(e -> handleSearchEvent());
        reportButton.addActionListener(e -> handleShowReport());
    }

    private JPanel createDetailsPanel() {
        categoryBox.addItem(NO_CATEGORY);
        for (String category : Event.CATEGORIES) {
            categoryBox.addItem(category);
        }

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Event Details"));

        addRow(panel, 0, "Event ID:", idField);
        addRow(panel, 1, "Event Name:", nameField);
        addRow(panel, 2, "Event Category:", categoryBox);
        addRow(panel, 3, "Venue:", venueField);
        addRow(panel, 4, "Maximum Capacity:", capacityField);
        addRow(panel, 5, "Event Status:", statusBox);
        return panel;
    }

    /** Puts one label and its input component on the same row. */
    private void addRow(JPanel panel, int row, String text, JComponent input) {
        GridBagConstraints position = new GridBagConstraints();
        position.gridy = row;
        position.insets = new Insets(4, 8, 4, 8);
        position.anchor = GridBagConstraints.WEST;

        position.gridx = 0;
        panel.add(new JLabel(text), position);

        position.gridx = 1;
        position.weightx = 1;
        position.fill = GridBagConstraints.HORIZONTAL;
        panel.add(input, position);
    }

    private JPanel createActionsPanel() {
        JPanel buttons = new JPanel(new GridLayout(3, 1, 0, 18));
        buttons.add(addButton);
        buttons.add(searchButton);
        buttons.add(reportButton);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Actions"));
        panel.setPreferredSize(new Dimension(230, 0));
        buttons.setPreferredSize(new Dimension(180, 160));
        panel.add(buttons);
        return panel;
    }

    private JScrollPane createReportPanel() {
        reportArea.setEditable(false);
        // A monospaced font keeps the report columns lined up.
        reportArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(reportArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Event Report"));
        scrollPane.setPreferredSize(new Dimension(0, 260));
        return scrollPane;
    }

    private void handleAddEvent() {
        try {
            int id = readNumber(idField, "Event ID");

            if (categoryBox.getSelectedIndex() == 0) {
                showError("Please select a category.");
                return;
            }

            int capacity = readNumber(capacityField, "Maximum capacity");
            Event event = new Event(id, nameField.getText(),
                    (String) categoryBox.getSelectedItem(), venueField.getText(),
                    capacity, (String) statusBox.getSelectedItem());

            if (!manager.addEvent(event)) {
                showError("An event with ID " + id + " already exists.");
                return;
            }

            JOptionPane.showMessageDialog(this,
                    "Event \"" + event.getName() + "\" was added.");
            clearFields();
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void handleSearchEvent() {
        try {
            int targetId = readNumber(idField, "Event ID");
            Event found = manager.searchEventByID(targetId);

            if (found == null) {
                reportArea.setText("No event was found with ID " + targetId + ".");
            } else {
                reportArea.setText("Event found\n\n" + found.getDetails());
            }
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void handleShowReport() {
        reportArea.setText(manager.generateReport());
    }

    /** Turns the text in a field into a number, with a readable error if it can't. */
    private int readNumber(JTextField field, String fieldName) {
        try {
            return Integer.parseInt(field.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " must be a whole number up to "
                    + Integer.MAX_VALUE + ".");
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Invalid input",
                JOptionPane.ERROR_MESSAGE);
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        categoryBox.setSelectedIndex(0);
        venueField.setText("");
        capacityField.setText("");
        statusBox.setSelectedIndex(0);
        idField.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Not serious: Swing just keeps its default look.
                System.out.println("Using the default look and feel.");
            }
            new EventGUI().setVisible(true);
        });
    }
}
