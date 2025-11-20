package ui;

import model.Transaction;

import javax.swing.*;
import javax.swing.border.TitledBorder;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

// panel that displayes all transactions (X's) of the currently selected account (Y)
// allows to remove specific transaction
@ExcludeFromJacocoGeneratedReport
public class TransactionPanel extends JPanel implements ActionListener {
    private FinflowGUI gui;
    private DefaultListModel<Transaction> listModel;
    private JList<Transaction> transactionList;
    private JButton removeButton;

    // EFFECTS: constructs the TransactionPanel and links it to the main GUI
    public TransactionPanel(FinflowGUI gui) {
        this.gui = gui;
        setLayout(new BorderLayout());
        setBorder(new TitledBorder("All transactions"));
        initializeList();
        initializeRemoveButton();
        updateTransactionList(gui.getCurrentTransactions());
    }

    // MODIFIES: this
    // EFFECTS: initialize JList component to display transactions
    private void initializeList() {
        listModel = new DefaultListModel<>();
        transactionList = new JList<>(listModel);
        transactionList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(transactionList);
        add(scrollPane, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: initializes the remove button and adds it to panel
    private void initializeRemoveButton() {
        removeButton = new JButton("Remove selected transaction");
        removeButton.setActionCommand("REMOVE_TRANSACTION");
        removeButton.addActionListener(this);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(removeButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    // MODIFIES: listModel
    // EFFECTS: updates JList to display given list of transactions
    public void updateTransactionList(List<Transaction> transactions) {
        listModel.clear();
        for (Transaction t : transactions) {
            listModel.addElement(t);
        }
        transactionList.revalidate();
        transactionList.repaint();
    }

    // REQUIRES: transaction selected in list
    // MODIFIES: gui.currentAccount
    // EFFECTS: removes selected transaction from current account's list
    // and updates GUI status
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("REMOVE_TRANSACTION")) {
            Transaction selectedTransaction = transactionList.getSelectedValue();
            if (selectedTransaction != null && gui.getCurrentAccount() != null) {
                gui.getCurrentAccount().deleteTransaction(selectedTransaction);
                gui.updateStatus();
                JOptionPane.showMessageDialog(this, "Transaction removed successfully", "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Please select transaction to remove.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

}
