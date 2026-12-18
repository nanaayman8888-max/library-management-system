package oop.java.project;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Main window. Polymorphism: the ArrayList holds LibraryItem references (Books and Magazines).
 * The ArrayList is the real data store; the DefaultListModel is only used to display it in the JList.
 */
public class LibraryGUI extends JFrame {
    // ArrayList: stores all library items (Books and Magazines)
    private final ArrayList<LibraryItem> items = new ArrayList<>();

    private final DefaultListModel<LibraryItem> model = new DefaultListModel<>();
    private final JList<LibraryItem> list = new JList<>(model);
    private int nextId = 1;

    public LibraryGUI() {
        super("Library Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(720, 400);
        setLocationRelativeTo(null);

        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setFont(new Font("SansSerif", Font.PLAIN, 14));
        add(new JScrollPane(list), BorderLayout.CENTER);

        JButton addBook = new JButton("Add Book");
        JButton addMag = new JButton("Add Magazine");
        JButton borrow = new JButton("Borrow");
        JButton ret = new JButton("Return");
        JButton fee = new JButton("Calculate Late Fee");

        JPanel buttons = new JPanel(new FlowLayout());
        for (JButton b : new JButton[]{addBook, addMag, borrow, ret, fee}) buttons.add(b);
        add(buttons, BorderLayout.SOUTH);

        addBook.addActionListener(e -> addBook());
        addMag.addActionListener(e -> addMagazine());
        borrow.addActionListener(e -> borrowItem());
        ret.addActionListener(e -> returnItem());
        fee.addActionListener(e -> showFee());
    }

    /** Rebuilds the JList display from the ArrayList (keeps the current selection). */
    private void refreshList() {
        int selectedIndex = list.getSelectedIndex();
        model.clear();
        for (LibraryItem item : items) model.addElement(item);
        if (selectedIndex >= 0 && selectedIndex < model.size()) list.setSelectedIndex(selectedIndex);
    }

    private void addBook() {
        String title = JOptionPane.showInputDialog(this, "Book title:");
        if (title == null || title.isBlank()) return;
        String author = JOptionPane.showInputDialog(this, "Author:");
        if (author == null || author.isBlank()) return;
        items.add(new Book(nextId++, title.trim(), author.trim())); // add to ArrayList
        refreshList();
    }

    private void addMagazine() {
        String title = JOptionPane.showInputDialog(this, "Magazine title:");
        if (title == null || title.isBlank()) return;
        String issue = JOptionPane.showInputDialog(this, "Issue number:");
        if (issue == null) return;
        try {
            items.add(new Magazine(nextId++, title.trim(), Integer.parseInt(issue.trim()))); // add to ArrayList
            refreshList();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Issue number must be a whole number.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private LibraryItem selected() {
        int index = list.getSelectedIndex();
        if (index < 0) {
            JOptionPane.showMessageDialog(this, "Please select an item first.",
                    "No selection", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return items.get(index); // read from the ArrayList
    }

    private void borrowItem() {
        LibraryItem item = selected();
        if (item == null) return;
        if (item.isBorrowed()) {
            JOptionPane.showMessageDialog(this, "This item is already borrowed.",
                    "Unavailable", JOptionPane.WARNING_MESSAGE);
            return;
        }
        item.setBorrowed(true);
        refreshList();
        JOptionPane.showMessageDialog(this, "Borrowed: " + item.getTitle());
    }

    private void returnItem() {
        LibraryItem item = selected();
        if (item == null) return;
        if (!item.isBorrowed()) {
            JOptionPane.showMessageDialog(this, "This item is not borrowed.",
                    "Cannot return", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Integer days = askDaysLate();
        if (days == null) return;
        item.setBorrowed(false);
        refreshList();
        JOptionPane.showMessageDialog(this, String.format(
                "Returned: %s%nLate fee: $%.2f", item.getTitle(), item.calculateLateFee(days)));
    }

    private void showFee() {
        LibraryItem item = selected();
        if (item == null) return;
        Integer days = askDaysLate();
        if (days == null) return;
        JOptionPane.showMessageDialog(this, String.format(
                "%s%n%d day(s) late -> fee: $%.2f", item.getTitle(), days, item.calculateLateFee(days)));
    }

    /** Returns days late, or null if cancelled/invalid. */
    private Integer askDaysLate() {
        String s = JOptionPane.showInputDialog(this, "Days late (0 if on time):", "0");
        if (s == null) return null;
        try {
            int d = Integer.parseInt(s.trim());
            if (d < 0) throw new NumberFormatException();
            return d;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a non-negative whole number.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibraryGUI().setVisible(true));
    }
}
