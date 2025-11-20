package ui;

import model.Transaction;
import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.List;

// simple frame to display filtered subset of transactions and button to reset main view
@ExcludeFromJacocoGeneratedReport
public class FilteredTransactionPanel extends JFrame implements ActionListener {
    private FinflowGUI gui;
    private List<Transaction> filteredTransactions;
    private JButton resetButton;

    // EFFECTS: constructs panel to show filtered transactions
    public FilteredTransactionPanel(FinflowGUI gui, List<Transaction> transactions, LocalDate start, LocalDate end) {
        super(String.format("Filtered transactions: %s to %s", start.toString(), end.toString()));
        this.gui = gui;
        this.filteredTransactions = transactions;

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 400);
        setLayout(new BorderLayout());

        setupList();
        setupButton();

        setLocationRelativeTo(gui);
    }

    // MODIFIES: this
    // EFFECTS: populates frame with filtered transaction list
    private void setupList() {
        DefaultListModel<Transaction> listModel = new DefaultListModel<>();
        if (filteredTransactions.isEmpty()) {
            listModel.addElement(new Transaction(LocalDate.now(), 0,
                    new model.Payee("N/A"), new model.Category("N/A"), "No transactions found in this range."));
        } else {
            for (Transaction t : filteredTransactions) {
                listModel.addElement(t);
            }
        }

        JList<Transaction> transactionList = new JList<>(listModel);
        add(new JScrollPane(transactionList), BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: creates and adds reset button
    private void setupButton() {
        resetButton = new JButton("Return to all transactions");
        resetButton.setActionCommand("RESET");
        resetButton.addActionListener(this);
        add(resetButton, BorderLayout.SOUTH);
    }

    // MODIFIES: gui.transactionPanel
    // EFFECTS: resets main transaction panel to display all transactions for
    // current account
    // closes this window
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("RESET")) {
            gui.getTransactionPanel().updateTransactionList(gui.getCurrentTransactions());
            dispose();
        }
    }

}
