package ui;

import model.Account;
import model.Finflow;
import model.ReportByMonth;
import model.Transaction;
import persistence.JsonReader;
import persistence.JsonWriter;
import model.Event;
import model.EventLog;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

// main graphical UI for Finflow application
// manages application state Finflow model and displays panels
@ExcludeFromJacocoGeneratedReport
public class FinflowGUI extends JFrame implements ActionListener {
    private int width = 1400;
    private int height = 800;
    private String jsonStore = "./data/finflow.json";
    private Finflow finflow;
    private Account currentAccount;

    private JMenu accountMenu;
    private JMenuItem loadMenuItem;
    private JMenuItem saveMenuItem;
    private JMenuItem addTransactionMenuItem;
    private JMenuItem filterTransactionMenuItem;
    private JLabel balanceLabel;

    private TransactionPanel transactionPanel;
    private ChartPanel chartPanel;
    private JPanel mainContentPanel;

    // EFFECTS: constructs the main Finflow GUI frame
    public FinflowGUI() {
        super("Finflow - Personal Budgeting Program");
        finflow = new Finflow();
        currentAccount = null;

        initializeGraphics();
        initializeActions();
    }

    // MODIFIES: this
    // EFFECTS: sets up the main frame, menu bar, and content panels
    private void initializeGraphics() {
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(width, height);
        setResizable(true);
        setLayout(new BorderLayout());

        addWindowListener(new WindowCloser());

        createMenuBar();

        balanceLabel = new JLabel("Status: No account selected");
        balanceLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        balanceLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(balanceLabel, BorderLayout.NORTH);

        mainContentPanel = new JPanel(new GridLayout(1, 2));
        transactionPanel = new TransactionPanel(this);
        chartPanel = new ChartPanel(this);

        mainContentPanel.add(transactionPanel);
        mainContentPanel.add(chartPanel);
        add(mainContentPanel, BorderLayout.CENTER);

        centreOnScreen();
        setVisible(true);

        promptLoadData();
    }

    // EFFECTS: handles window closing event to prompt user to save before exiting
    @ExcludeFromJacocoGeneratedReport
    private class WindowCloser extends java.awt.event.WindowAdapter {
        @Override
        public void windowClosing(java.awt.event.WindowEvent windowEvent) {
            confirmExitAndSave();
        }
    }

    // MODIFIES: jsonStore file if user chooses to save
    // EFFECTS: displays confirmation window asking user if they want to save
    // current state before exiting app
    private void confirmExitAndSave() {
        int response = JOptionPane.showConfirmDialog(this,
                "Do you want to save the current state of Finflow app before exiting?",
                "Confirm Exit",
                JOptionPane.YES_NO_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (response == JOptionPane.YES_OPTION) {
            saveFinflow();
            printLog();
            System.exit(0);
        } else if (response == JOptionPane.NO_OPTION) {
            printLog();
            System.exit(0);
        }

    }

    // EFFECTS: prints all logged events to the console
    private void printLog() {
        System.out.println("\n--- Finflow Event Log ---");
        EventLog el = EventLog.getInstance();
        if (!el.iterator().hasNext()) {
            System.out.println("No events were logged.");
            return;
        }

        for (Event event : el) {
            System.out.println(event.toString());
            System.out.println("---");
        }
        System.out.println("--- End of Log ---");
    }

    // MODIFIES: this
    // EFFECTS: creates and sets up the menu bar with file, account, and actions
    // menus
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        accountMenu = new JMenu("Account");
        JMenu actionMenu = new JMenu("Actions");

        loadMenuItem = createMenuItem(fileMenu, "Load state", "LOAD");
        saveMenuItem = createMenuItem(fileMenu, "Save state", "SAVE");
        createMenuItem(accountMenu, "Select account", "SELECT_ACCOUNT");
        createMenuItem(accountMenu, "Add new account", "ADD_ACCOUNT");

        addTransactionMenuItem = createMenuItem(actionMenu, "Add new transaction", "ADD_TRANSACTION");
        filterTransactionMenuItem = createMenuItem(actionMenu, "Filter transactions by date", "FILTER_TRANSACTIONS");

        createMenuItem(actionMenu, "Show all transactions", "SHOW_ALL");
        createMenuItem(actionMenu, "Monthly Spending Report", "MONTHLY_REPORT");
        createMenuItem(actionMenu, "Category Spending Report", "CATEGORY_REPORT");

        menuBar.add(fileMenu);
        menuBar.add(accountMenu);
        menuBar.add(actionMenu);
        setJMenuBar(menuBar);
    }

    // MODIFIES: menu
    // EFFECTS: creates a JMenuItem, adds it to the menu, sets its action command,
    // registers this as its listener
    private JMenuItem createMenuItem(JMenu menu, String label, String command) {
        JMenuItem item = new JMenuItem(label);
        item.setActionCommand(command);
        item.addActionListener(this);
        menu.add(item);
        return item;
    }

    // MODIFIES: this
    // EFFECTS: initializes initial account and categories to ensure functional
    // state for new users
    private void initializeActions() {
        finflow.addAccount(new Account("Main account"));
        currentAccount = finflow.getAccounts().get(0);
        finflow.addCategory(new model.Category("Groceries"));
        finflow.addCategory(new model.Category("Rent"));
        updateStatus();
    }

    // REQUIRES: all componenets and menu items initialized
    // MODIFIES: finflow state
    // EFFECTS: responds to menu item clicks based on their action command
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (command.equals("LOAD")) {
            loadFinflow();
        } else if (command.equals("SAVE")) {
            saveFinflow();
        } else if (command.equals("SELECT_ACCOUNT")) {
            selectAccountDialog();
        } else if (command.equals("ADD_ACCOUNT")) {
            addAccountDialog();
        } else if (command.equals("ADD_TRANSACTION")) {
            if (checkAccountSelected()) {
                new TransactionDialog(this).setVisible(true);
            }
        } else if (command.equals("FILTER_TRANSACTIONS")) {
            if (checkAccountSelected()) {
                new FilterDialog(this).setVisible(true);
            }
        } else {
            handleReportCommands(command);
        }
    }

    // EFFECTS: handles all report and display commands (SHOW_ALL, MONTHLY_REPORT,
    // CATEGORY_REPORT)
    private void handleReportCommands(String command) {
        if (command.equals("SHOW_ALL")) {
            showAllTransactions();
        } else if (command.equals("MONTHLY_REPORT")) {
            showMonthlyReportDialog();
        } else if (command.equals("CATEGORY_REPORT")) {
            showCategoryReportDialog();
        }
    }

    // EFFECTS: returns finflow model instance
    public Finflow getFinflow() {
        return finflow;
    }

    // EFFECTS: returns currently selected account
    public Account getCurrentAccount() {
        return currentAccount;
    }

    // MODIFIES: this
    // EFFECTS: sets currently selected account
    public void setCurrentAccount(Account account) {
        this.currentAccount = account;
    }

    // EFFECTS: returns list of all transactions for current account or empty list
    // if none selected
    public List<Transaction> getCurrentTransactions() {
        return currentAccount != null ? currentAccount.getTransactions() : java.util.Collections.emptyList();
    }

    // EFFECTS: returns TransactionPanel instance
    public TransactionPanel getTransactionPanel() {
        return transactionPanel;
    }

    // EFFECTS: returns ChartPanel instance
    public ChartPanel getChartPanel() {
        return chartPanel;
    }

    // EFFECTS: shows an error dialog if no account is selected
    // returns true if account is selected, false otherwise
    private boolean checkAccountSelected() {
        if (currentAccount == null) {
            JOptionPane.showMessageDialog(this,
                    "Please select an account first.",
                    "No account selected",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    // MODIFIES: this, transactionPanel
    // EFFECTS: updates the TransactionPanel to display only the filtered list
    public void displayFilteredTransactions(List<Transaction> filteredList, LocalDate start, LocalDate end) {
        if (currentAccount == null) {
            return;
        }

        transactionPanel.updateTransactionList(filteredList);

        balanceLabel.setText(String.format("Current account: %s | Balance: $%.2f (Filtered: %s to %s)",
                currentAccount.getName(),
                currentAccount.balance(),
                start.toString(),
                end.toString()));
    }

    // MODIFIES: this, transactionPanel
    // EFFECTS: resets TransactionPanel to show all transactions for current account
    public void showAllTransactions() {
        if (currentAccount != null) {
            updateStatus();
        }
    }

    // EFFECTS: generates monthly spending report, formats it as string, displays it
    // in dialog
    private void showMonthlyReportDialog() {
        if (!checkAccountSelected()) {
            return;
        }

        ReportByMonth report = new ReportByMonth();
        report.generateReport(currentAccount);

        if (report.getMonthSpends().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No spending transactions found for a monthly report.",
                    "Report unavailable", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== Monthly Spending Report for ").append(currentAccount.getName()).append(" ===\n");
        sb.append("--------------------------------------------------\n");

        sb.append(String.format("%-10s %-10s %15s\n", "Year", "Month", "Total Spent"));
        sb.append("--------------------------------------------------\n");

        for (model.MonthSpend ms : report.getMonthSpends()) {
            appendMonthlySpendingLine(sb, ms);
        }

        new ReportDialog(this, "Monthly Spending Report", sb.toString()).setVisible(true);
    }

    // MODIFIES: sb
    // EFFECTS: formats single MonthSpend entry and appends it to StringBuilder
    private void appendMonthlySpendingLine(StringBuilder sb, model.MonthSpend ms) {
        if (ms.getTotal() < 0) {
            int monthNumber = ms.getMonth();

            String monthName = java.time.Month.of(monthNumber).toString();

            String formattedMonth = String.format("%s (%d)",
                    monthName.substring(0, 1) + monthName.substring(1).toLowerCase(),
                    monthNumber);

            sb.append(String.format("%-10d %-20s $%14.2f\n",
                    ms.getYear(),
                    formattedMonth,
                    -ms.getTotal()));
        }
    }

    // EFFECTS: prompts for month/year, generates category report for that period,
    // formats and displays it
    private void showCategoryReportDialog() {
        if (!checkAccountSelected()) {
            return;
        }

        int[] period = promptForReportPeriod();
        if (period == null) {
            return;
        }

        int month = period[0];
        int year = period[1];

        model.ReportByCategory report = new model.ReportByCategory();
        report.generateReport(currentAccount, month, year);

        displayCategoryReportResults(report, month, year);
    }

    // EFFECTS: prompts user for valid month and year
    // returns array {month, year} if valid or null otherwise
    private int[] promptForReportPeriod() {
        String monthStr = JOptionPane.showInputDialog(this, "Enter month (1-12):");
        if (monthStr == null) {
            return null;
        }

        String yearStr = JOptionPane.showInputDialog(this, "Enter year (ex: 2025):");
        if (yearStr == null) {
            return null;
        }

        try {
            int month = Integer.parseInt(monthStr);
            int year = Integer.parseInt(yearStr);

            if (month < 1 || month > 12) {
                JOptionPane.showMessageDialog(this, "Month must be between 1 and 12.", "Input error",
                        JOptionPane.ERROR_MESSAGE);
                return null;
            }
            return new int[] { month, year };
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid month or year input.", "Input error.",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    // EFFECTS: formats and displays category report results in dialog
    private void displayCategoryReportResults(model.ReportByCategory report, int month, int year) {
        if (report.getCategorySpends().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No spending data available for that period.", "Report unavailable",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String monthName = java.time.Month.of(month).name();

        String titleCaseMonthName = monthName.substring(0, 1) + monthName.substring(1).toLowerCase();

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("=== Category Spending Report for %s %d ===\n", titleCaseMonthName, year));
        sb.append("--------------------------------------------------\n");
        sb.append(String.format("%-30s %15s\n", "Category", "Total Spent"));
        sb.append("--------------------------------------------------\n");

        for (model.CategorySpend cs : report.getCategorySpends()) {
            if (cs.getTotal() < 0) {
                sb.append(String.format("%-30s $%14.2f\n",
                        cs.getCategory().getName(),
                        -cs.getTotal()));
            }
        }

        new ReportDialog(this, "Category Spending Report", sb.toString()).setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: updates balance label, transaction list, and chart display
    public void updateStatus() {
        if (currentAccount != null) {
            balanceLabel.setText(String.format("Current Account: %s | Balance: $%.2f",
                    currentAccount.getName(), currentAccount.balance()));
            transactionPanel.updateTransactionList(currentAccount.getTransactions());
            chartPanel.repaint();
        } else {
            balanceLabel.setText("Status: no account selected");
            transactionPanel.updateTransactionList(java.util.Collections.emptyList());
            chartPanel.repaint();
        }
    }

    // MODIFIES: Account list
    // EFFECTS: prompts user for new account name and adds it to Finflow
    private void addAccountDialog() {
        String name = JOptionPane.showInputDialog(this, "Enter new account name:", "Add account",
                JOptionPane.PLAIN_MESSAGE);

        if (name != null && !name.trim().isEmpty()) {
            processNewAccountName(name);
        }
    }

    // MODIFIES: finflow, currentAccount
    // EFFECTS: checks if account name exists
    // if not, creates new account, adds it to finflow, sets it as current if none
    // is set, updates GUI
    // displays success or error message
    private void processNewAccountName(String name) {
        String trimmedName = name.trim();
        Account existing = null;

        for (Account a : finflow.getAccounts()) {
            if (a.getName().equalsIgnoreCase(trimmedName)) {
                existing = a;
                break;
            }
        }

        if (existing == null) {
            Account newAccount = new Account(trimmedName);
            finflow.addAccount(newAccount);
            JOptionPane.showMessageDialog(this, "Account '" + trimmedName + "' added.", "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            if (currentAccount == null) {
                currentAccount = newAccount;
            }
            updateStatus();
        } else {
            JOptionPane.showMessageDialog(this, "Account '" + trimmedName + "' already exists.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: currentAccount
    // EFFECTS: displays dialog allowing user to select existing account
    private void selectAccountDialog() {
        List<Account> accounts = finflow.getAccounts();
        if (accounts.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No accounts available. Please add one first.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Account[] accountArray = accounts.toArray(new Account[0]);

        Account selected = (Account) JOptionPane.showInputDialog(this,
                "Select account:",
                "Select account",
                JOptionPane.PLAIN_MESSAGE,
                null,
                accountArray,
                currentAccount != null ? currentAccount : accountArray[0]);

        if (selected != null) {
            currentAccount = selected;
            updateStatus();
            JOptionPane.showMessageDialog(this, "Account '" + selected.getName() + "' selected.", "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        }
    }

    // MODIFES: jsonStore file
    // EFFECTS: saves current Finflow state to file, displaying a success or error
    // message;
    private void saveFinflow() {
        JsonWriter writer = new JsonWriter(jsonStore);
        try {
            writer.open();
            writer.write(finflow);
            writer.close();
            JOptionPane.showMessageDialog(this, "Successfully saved state to " + jsonStore, "Save successful",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Error: unable to write to file " + jsonStore, "Save error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: Finflow state, currentAccount
    // EFFECTS: loads Finflow state from file, displaying success or error message
    private void loadFinflow() {
        JsonReader reader = new JsonReader(jsonStore);
        try {
            finflow = reader.read();
            currentAccount = finflow.getAccounts().isEmpty() ? null : finflow.getAccounts().get(0);
            updateStatus();
            JOptionPane.showMessageDialog(this, "Successfullt loaded state from " + jsonStore, "Load successful",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error: unable to read from file " + jsonStore + ". Starting with current data.", "Load error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: prompts user with Yes/No dialog to load data on startup
    private void promptLoadData() {
        int response = JOptionPane.showConfirmDialog(this,
                "Would you like to load previously saved data?",
                "Load data on startup",
                JOptionPane.YES_NO_OPTION);

        if (response == JOptionPane.YES_OPTION) {
            loadFinflow();
        }
    }

    // MODIFIES: this
    // EFFETS: location of frame is set so frame is centered on desktop
    private void centreOnScreen() {
        Dimension scrn = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((scrn.width - getWidth()) / 2, (scrn.height - getHeight()) / 2);
    }

    public static void main(String[] args) {
        new FinflowGUI();
    }

}
