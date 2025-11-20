package ui;

import model.Transaction;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

// dialog window for filtering transactions based on specified date range
// display subset of X's
@ExcludeFromJacocoGeneratedReport
public class FilterDialog extends JDialog implements ActionListener {
    private FinflowGUI gui;
    private JTextField startDateField;
    private JTextField endDateField;
    private JButton filterButton;

    // EFFECTS: constructs dialog, setting up components and linking to main GUI
    public FilterDialog(FinflowGUI gui) {
        super(gui, "Filter transactions by Date", true);
        this.gui = gui;
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Start date (YYYY-MM-DD):"));
        startDateField = new JTextField();
        add(startDateField);

        add(new JLabel("End date (YYYY-MM-DD):"));
        endDateField = new JTextField();
        add(endDateField);

        filterButton = new JButton("Filter transactions");
        filterButton.setActionCommand("FILTER");
        filterButton.addActionListener(this);
        add(new JLabel(""));
        add(filterButton);

        pack();
        setLocationRelativeTo(gui);
    }

    // REQUIRES: data fields in YYYY-MM-DD format
    // MODIFIES: gui.transactionPanel
    // EFFECTS: parses date inputs, filters current account's transactions,
    // updates transaction panel to show only filtered list, and closes dialog
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("FILTER")) {
            try {
                LocalDate startDate = LocalDate.parse(startDateField.getText().trim());
                LocalDate endDate = LocalDate.parse(endDateField.getText().trim());

                if (startDate.isAfter(endDate)) {
                    JOptionPane.showMessageDialog(this, "Start date cannot be after End date.", "Input error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                List<Transaction> filteredList = filterTransactions(startDate, endDate);

                gui.displayFilteredTransactions(filteredList, startDate, endDate);

                dispose();

            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Invalid date format. Use YYYY-MM-DD.", "Input error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // EFFECTS: filters current account's transactions to include only those
    // whose date is between or equal to startDate and endDate
    private List<Transaction> filterTransactions(LocalDate startDate, LocalDate endDate) {
        List<Transaction> allTransactions = gui.getCurrentAccount().getTransactions();
        List<Transaction> filtered = new ArrayList<>();
        for (Transaction t : allTransactions) {
            LocalDate date = t.getDate();
            if (!date.isBefore(startDate) && !date.isAfter(endDate)) {
                filtered.add(t);
            }
        }
        return filtered;
    }

}
