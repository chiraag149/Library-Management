package library;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;

public class LibraryApp extends JFrame {
    private final BookDao bookDao = new BookDao();
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "ISBN", "Title", "Author", "Category", "Year", "Status"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable table = new JTable(tableModel);
    private final JTextField searchField = new JTextField(24);
    private final JTextField isbnField = new JTextField(20);
    private final JTextField titleField = new JTextField(20);
    private final JTextField authorField = new JTextField(20);
    private final JTextField categoryField = new JTextField(20);
    private final JTextField yearField = new JTextField(20);
    private final JComboBox<String> availabilityBox = new JComboBox<>(new String[]{"Available", "Issued", "Reserved"});
    private int selectedId = 0;

    public LibraryApp() {
        super("Digital Library Management System");
        configureLookAndFeel();
        buildUi();
        bindEvents();
        refreshTable();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                Database.initialize();
                new LibraryApp().setVisible(true);
            } catch (SQLException exception) {
                showStartupError(exception);
            }
        });
    }

    private static void showStartupError(SQLException exception) {
        JOptionPane.showMessageDialog(
                null,
                "Database connection failed.\n\nMake sure h2.jar is inside the lib folder.\n\n" + exception.getMessage(),
                "Startup Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    private void configureLookAndFeel() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    return;
                }
            }
        } catch (Exception ignored) {
            // The default Swing look and feel is a fine fallback.
        }
    }

    private void buildUi() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(980, 620));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(14, 14));
        root.setBorder(new EmptyBorder(16, 16, 16, 16));
        root.setBackground(new Color(245, 247, 250));
        setContentPane(root);

        JLabel heading = new JLabel("Digital Library Management System");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        root.add(heading, BorderLayout.NORTH);

        root.add(createFormPanel(), BorderLayout.WEST);
        root.add(createTablePanel(), BorderLayout.CENTER);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setPreferredSize(new Dimension(310, 0));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(218, 224, 232)),
                new EmptyBorder(16, 16, 16, 16)
        ));
        panel.setBackground(Color.WHITE);

        addField(panel, "ISBN", isbnField, 0);
        addField(panel, "Title", titleField, 1);
        addField(panel, "Author", authorField, 2);
        addField(panel, "Category", categoryField, 3);
        addField(panel, "Publication Year", yearField, 4);
        addField(panel, "Status", availabilityBox, 5);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttons.setBackground(Color.WHITE);
        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        addButton.addActionListener(event -> addBook());
        updateButton.addActionListener(event -> updateBook());
        deleteButton.addActionListener(event -> deleteBook());
        clearButton.addActionListener(event -> clearForm());

        GridBagConstraints constraints = baseConstraints();
        constraints.gridy = 6;
        constraints.gridwidth = 2;
        constraints.insets = new Insets(16, 0, 0, 0);
        panel.add(buttons, constraints);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(new Color(245, 247, 250));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        searchPanel.setBackground(new Color(245, 247, 250));
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");
        searchPanel.add(new JLabel("Search"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        table.setRowHeight(28);
        table.setSelectionBackground(new Color(211, 232, 255));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.removeColumn(table.getColumnModel().getColumn(0));

        searchButton.addActionListener(event -> refreshTable());
        showAllButton.addActionListener(event -> {
            searchField.setText("");
            refreshTable();
        });

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private void addField(JPanel panel, String label, java.awt.Component field, int row) {
        GridBagConstraints labelConstraints = baseConstraints();
        labelConstraints.gridx = 0;
        labelConstraints.gridy = row;
        labelConstraints.weightx = 0;
        labelConstraints.insets = new Insets(0, 0, 10, 10);
        panel.add(new JLabel(label), labelConstraints);

        GridBagConstraints fieldConstraints = baseConstraints();
        fieldConstraints.gridx = 1;
        fieldConstraints.gridy = row;
        fieldConstraints.weightx = 1;
        fieldConstraints.insets = new Insets(0, 0, 10, 0);
        panel.add(field, fieldConstraints);
    }

    private GridBagConstraints baseConstraints() {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.anchor = GridBagConstraints.WEST;
        constraints.gridx = 0;
        constraints.weightx = 1;
        return constraints;
    }

    private void bindEvents() {
        table.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int modelRow = table.convertRowIndexToModel(table.getSelectedRow());
                selectedId = (int) tableModel.getValueAt(modelRow, 0);
                isbnField.setText(String.valueOf(tableModel.getValueAt(modelRow, 1)));
                titleField.setText(String.valueOf(tableModel.getValueAt(modelRow, 2)));
                authorField.setText(String.valueOf(tableModel.getValueAt(modelRow, 3)));
                categoryField.setText(String.valueOf(tableModel.getValueAt(modelRow, 4)));
                yearField.setText(String.valueOf(tableModel.getValueAt(modelRow, 5)));
                availabilityBox.setSelectedItem(String.valueOf(tableModel.getValueAt(modelRow, 6)));
            }
        });
    }

    private void addBook() {
        try {
            bookDao.insert(readForm(false));
            clearForm();
            refreshTable();
            showMessage("Book added successfully.");
        } catch (Exception exception) {
            showError(exception);
        }
    }

    private void updateBook() {
        if (selectedId == 0) {
            showMessage("Select a book from the table first.");
            return;
        }

        try {
            bookDao.update(readForm(true));
            clearForm();
            refreshTable();
            showMessage("Book updated successfully.");
        } catch (Exception exception) {
            showError(exception);
        }
    }

    private void deleteBook() {
        if (selectedId == 0) {
            showMessage("Select a book from the table first.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this, "Delete selected book?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            bookDao.delete(selectedId);
            clearForm();
            refreshTable();
            showMessage("Book deleted successfully.");
        } catch (SQLException exception) {
            showError(exception);
        }
    }

    private Book readForm(boolean includeId) {
        String isbn = required(isbnField, "ISBN");
        String title = required(titleField, "Title");
        String author = required(authorField, "Author");
        String category = required(categoryField, "Category");
        int year = parseYear();
        String availability = String.valueOf(availabilityBox.getSelectedItem());

        if (includeId) {
            return new Book(selectedId, isbn, title, author, category, year, availability);
        }
        return new Book(isbn, title, author, category, year, availability);
    }

    private String required(JTextField field, String name) {
        String value = field.getText().trim();
        if (value.isEmpty()) {
            throw new IllegalArgumentException(name + " is required.");
        }
        return value;
    }

    private int parseYear() {
        try {
            int year = Integer.parseInt(yearField.getText().trim());
            if (year < 1000 || year > 9999) {
                throw new NumberFormatException();
            }
            return year;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Publication year must be a valid four digit year.");
        }
    }

    private void refreshTable() {
        try {
            tableModel.setRowCount(0);
            for (Book book : bookDao.findAll(searchField.getText())) {
                tableModel.addRow(new Object[]{
                        book.getId(),
                        book.getIsbn(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getCategory(),
                        book.getPublicationYear(),
                        book.getAvailability()
                });
            }
        } catch (SQLException exception) {
            showError(exception);
        }
    }

    private void clearForm() {
        selectedId = 0;
        isbnField.setText("");
        titleField.setText("");
        authorField.setText("");
        categoryField.setText("");
        yearField.setText("");
        availabilityBox.setSelectedIndex(0);
        table.clearSelection();
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Library", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(Exception exception) {
        JOptionPane.showMessageDialog(this, exception.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
