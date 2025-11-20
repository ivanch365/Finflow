package ui;

import model.Category;
import model.Payee;
import model.Transaction;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

// dialog window for adding new transaction to the current account
// add X to Y 
public class TransactionDialog extends JDialog implements ActionListener {
    private FinflowGUI gui;
    private JTextField amountField;
    private JTextField dateField;
    private JTextField payeeField;
    private JTextField categoryField;
    private JTextField commentField;
    private JComboBox<String> typeCombo;
    private JButton addButton;

    // EFFECTS: constructs dialog, setting up components and linking to main GUI
    public TransactionDialog(FinflowGUI gui) {
        super(gui, "Add new transaction", true);
        this.gui = gui;
        setLayout(new GridLayout(8, 2, 10, 10));
        setupFields();
        addButton = new JButton("Add transaction");
        addButton.setActionCommand("ADD");
        addButton.addActionListener(this);
        add(new JLabel(""));
        add(addButton);
        pack();
        setLocationRelativeTo(gui);

    }

    // MODIFIES: this
    // EFFECTS: initializes all input fields and labels in the dialog
    private void setupFields() {
        add(new JLabel("Amount:"));
        amountField = new JTextField();
        add(amountField);

        add(new JLabel("Type:"));
        typeCombo = new JComboBox<>(new String[] { "Deposit", "Payment" });
        add(typeCombo);

        add(new JLabel("Date (YYYY-MM-DD, today for empty):"));
        dateField = new JTextField(LocalDate.now().toString());
        add(dateField);

        add(new JLabel("Recipient/Sender (Payee):"));
        payeeField = new JTextField();
        add(payeeField);

        add(new JLabel("Category:"));
        categoryField = new JTextField();
        add(categoryField);

        add(new JLabel("Description (comment):"));
        commentField = new JTextField();
        add(commentField);

    }

    // REQUIRES: fields contain valid, non-empty data
    // MODIFIES: gui.currentAccount, gui.finflow
    // EFFECTS: parses input fields, creates new Payee/Category if necessary,
    // adds transaction to the current account
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("ADD")) {
            if (processAndAddTransaction()) {
                dispose();
            }
        }
    }

    // MODIFIES: gui.currentAccount, gui.finflow
    // EFFECTS: validates all inputs, creates transaction, adds it to model,
    // updates GUI. returns true on success, false otherwise
    private boolean processAndAddTransaction() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            String type = (String) typeCombo.getSelectedItem();
            LocalDate date = parseDate(dateField.getText());

            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Amount must be positive.", "Input error",
                        JOptionPane.ERROR_MESSAGE);
                return false;
            }

            double finalAmount = (type.equals("Payment")) ? -amount : amount;

            Payee payee = findOrCreatePayee(payeeField.getText());
            Category category = findOrCreateCategory(categoryField.getText());
            String comment = commentField.getText();

            Transaction transaction = new Transaction(date, finalAmount, payee, category, comment);

            if (gui.getCurrentAccount().addTransaction(transaction)) {
                gui.updateStatus();
                JOptionPane.showMessageDialog(this, "Transaction added successfully", "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                return true;
            } else {
                JOptionPane.showMessageDialog(this, "Transaction declines: Insufficient funds.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid amount format.", "Input error", JOptionPane.ERROR_MESSAGE);
            return false;
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Invalid date format: Use YYYY-MM-DD.", "Input error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    // EFFECTS: validates all inputs, calculates final amount, finds/creates
    //          Payee and Category, returns a new Transaction object
    //          returns null if validation fails, for example, amount is invalid
    private Transaction createAndValidateTransaction() throws DateTimeParseException, NumberFormatException {
        double amount = Double.parseDouble(amountField.getText());
        String type = (String) typeCombo.getSelectedItem();
        LocalDate date = parseDate(dateField.getText());

        if (amount <= 0) {
            JOptionPane.showMessageDialog(this, "Amount must be positive.", "Input error",
            JOptionPane.ERROR_MESSAGE);
            return null;
        }

        double finalAmount = (type.equals("Payment")) ? -amount : amount;

        Payee payee = findOrCreatePayee(payeeField.getText());
        Category category = findOrCreateCategory(categoryField.getText());
        String comment = commentField.getText();

        return new Transaction(date, finalAmount, payee, category, comment);
    }

    // EFFECTS: parses date string
    // if empty or invalid, returns today's date
    private LocalDate parseDate(String dateStr) throws DateTimeParseException {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return LocalDate.now();
        }
        return LocalDate.parse(dateStr.trim());
    }

    // MODIFIES: gui.finflow
    // EFFECTS: finds an existing payee or creates and adds new one to Finflow
    private Payee findOrCreatePayee(String name) {
        String trimmedName = name.trim();
        List<Payee> payees = gui.getFinflow().getPayees();
        for (Payee p : payees) {
            if (p.getName().equalsIgnoreCase(trimmedName)) {
                return p;
            }
        }
        Payee newPayee = new Payee(trimmedName);
        gui.getFinflow().addPayee(newPayee);
        return newPayee;
    }

    // MODIFES: gui.finflow
    // EFFECTS: finds existing category or creates and adds new one to Finflow
    private Category findOrCreateCategory(String name) {
        String trimmedName = name.trim();
        List<Category> categories = gui.getFinflow().getCategories();
        for (Category c : categories) {
            if (c.getName().equalsIgnoreCase(trimmedName)) {
                return c;
            }
        }
        Category newCategory = new Category(trimmedName);
        gui.getFinflow().addCategory(newCategory);
        return newCategory;
    }

}
