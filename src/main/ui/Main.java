package ui;

import model.*;
import model.Event;
import model.EventLog;

import java.time.LocalDate;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.util.List;

import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;

@ExcludeFromJacocoGeneratedReport
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Finflow finflow = new Finflow();
    private static final String JSON_STORE = "./data/finflow.json";
    private static Account currentAccount = null;

    public static void main(String[] args) {
        System.out.println("=== Finflow - your Personal Finance Tracker ===");
        System.out.println("Welcome!");

        Main app = new Main();
        app.loadOnStartup();

        app.run();
    }

    // EFFECTS: prompts user to load data from file on startup
    private void loadOnStartup() {
        System.out.print("Load previous data from " + JSON_STORE + "? (y/n): ");
        String response = scanner.nextLine().trim().toLowerCase();
        if (response.equals("y")) {
            loadFinflow();
        }
    }

    // EFFECTS: initializes application loop and runs it until user enters 'q'
    // command, displays menu to user,
    // reads and processes user command
    public void run() {
        boolean running = true;
        while (running) {
            displayMenu();
            String command = scanner.nextLine().trim().toLowerCase();

            running = processCommand(command);

            System.out.println();
        }
        scanner.close();
    }

    // EFFECTS: processes user command
    private boolean processCommand(String command) {
        switch (command) {
            case "b":
                showBalance();
                return true;
            case "h":
                showHelp();
                return true;
            case "q":
                System.out.println("Thank you for using Finflow! See you soon.");
                printLog();
                return false;
        }

        if (handleSaveLoadCommands(command)) {
            return true;
        }

        handleGroupCommands(command);

        return true;
    }

    // EFFECTS: prints all logged events to console
    private void printLog() {
        System.out.println("\n--- Event Log ---");
        EventLog el = EventLog.getInstance();
        if (!el.iterator().hasNext()) {
            System.out.println("No events were logged.");
        }

        for (Event event : el) {
            System.out.println(event.toString());
            System.out.println("---");
        }
        System.out.println("--- End of Log ---");
    }

    // EFFECTS: handles account, payee, category, transaction commands
    // returns true if known command group was processed, otherwise prints "Uknown
    // command"
    private boolean handleGroupCommands(String command) {
        if (command.startsWith("a/")) {
            handleAccountCommands(command);
        } else if (command.startsWith("p/")) {
            handlePayeeCommands(command);
        } else if (command.startsWith("cat/")) {
            handleCategoryCommands(command);
        } else if (!handleTransactionAndReportCommands(command)) {
            System.out.println("Unknown command. Type 'h' to view all available commands.");
        }
        return true;
    }

    // REQUIRES: command with "e", "d", "m/r", "c/r", "t/l", "t/d"
    // application must have account selected
    // MODIFIES: current account's list of transactions
    // EFFECTS: account state is updated
    private boolean handleTransactionAndReportCommands(String command) {
        switch (command) {
            case "e":
                addExpense();
                return true;
            case "d":
                addDeposit();
                return true;
            case "m/r":
                showMonthlyReport();
                return true;
            case "c/r":
                showCategoryReport();
                return true;
            case "t/l":
                listTransactions();
                return true;
            case "t/d":
                deleteTransaction();
                return true;
            default:
                return false;
        }
    }

    // REQUIRES: command with "a/a", "a/s", "a/l"
    // MODIFIES: list of all available accounts
    // EFFECTS: account is created and added to application's account list / changed
    // list is displayed
    private void handleAccountCommands(String command) {
        switch (command) {
            case "a/a":
                addAccount();
                break;
            case "a/s":
                selectAccount();
                break;
            case "a/l":
                listAccounts();
                break;
            default:
        }
    }

    // REQUIRES: command with "p/a", "p/l"
    // MODIFIES: list of payees
    // EFFECTS: payee is created and added to the list / list displayed
    private void handlePayeeCommands(String command) {
        switch (command) {
            case "p/a":
                addPayee();
                break;
            case "p/l":
                listPayees();
                break;
        }
    }

    // REQUIRES: command with "s" and "l"
    // EFFECTS: processes "s" and "l" commands
    // returns true if command was handled, false otherwise
    private boolean handleSaveLoadCommands(String command) {
        switch (command) {
            case "s":
                saveFinflow();
                return true;
            case "l":
                loadFinflow();
                return true;
            default:
                return false;
        }
    }

    // REQUIRES: command with "cat/a", "cat/l"
    // MODIFIES: list of categories
    // EFFECTS: category is created and added to application's account list /
    // list is displayed
    private void handleCategoryCommands(String command) {
        switch (command) {
            case "cat/a":
                addCategory();
                break;
            case "cat/l":
                listCategories();
                break;
        }
    }

    // EFFECTS: displays current account status (name and balance) or a prompt to
    // select one,
    // followed by prompt for next command
    private static void displayMenu() {
        System.out.println("----------------------");
        if (currentAccount != null) {
            System.out.printf("Current Account: %s (Balance: $%.2f)\n",
                    currentAccount.getName(), currentAccount.balance());
        } else {
            System.out.println("No account selected. Use 'a/a' to create or 'a/s' to select.");
        }
        System.out.println("Enter command (h for help): ");
    }

    // EFFECTS: prints list of all available command codes and their descriptions to
    // console
    private static void showHelp() {
        System.out.println("\n=== Available Commands ===");
        System.out.println("Transactions:");
        System.out.println("e       - Add expense");
        System.out.println("d       - Add deposit");
        System.out.println("t/l     - List all transactions");
        System.out.println("t/d     - Delete transaction");
        System.out.println("Accounts:");
        System.out.println("a/a     - Add new account");
        System.out.println("a/s     - Select account");
        System.out.println("a/l     - List all accounts");
        System.out.println("Payees:");
        System.out.println("p/a     - Add new payee");
        System.out.println("p/l     - List all payees");
        System.out.println("Program:");
        System.out.println("cat/a   - Add new category");
        System.out.println("cat/l   - List all categories");
        System.out.println("m/r     - Monthly spending report");
        System.out.println("c/r     - Category spending report");
        System.out.println("b       - Show current balance");
        System.out.println("s       - Save current state to file");
        System.out.println("l       - Load state from file");
        System.out.println("h       - Show help menu");
        System.out.println("q       - Quit program");

    }

    // REQUIRES: account must be selected (currentAccount != null)
    // MODIFIES: currentAccount (through call of addTransaction)
    // EFFECTS: prompts user for expense amount, confirms it, ensuring it is
    // negative, and calls addTransaction.
    // prints error message if amount is invalid or no account is selected
    private static void addExpense() {
        if (!checkAccountSelected()) {
            return;
        }

        System.out.print("Enter expense amount: ");
        String input = scanner.nextLine().trim();
        double amount = 0;

        try {
            amount = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Transaction cancelled.");
            return;
        }

        if (amount > 0) {
            amount = -amount;
        }

        addTransaction(amount);
    }

    // REQUIRES: account must be selected (currentAccount != null)
    // MODIFIES: currentAccount (through call of addTransaction)
    // EFFECTS: rompts user for deposit amount, confirms it, ensuring it is
    // negative, and calls addTransaction.
    // prints error message if amount is invalid or no account is selected
    private static void addDeposit() {
        if (!checkAccountSelected()) {
            return;
        }

        System.out.println("Enter deposit amount: ");
        String input = scanner.nextLine().trim();
        double amount = 0;

        try {
            amount = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Transaction cancelled.");
            return;
        }

        if (amount < 0) {
            amount = -amount;
        }

        addTransaction(amount);
    }

    // REQUIRES: account must be selected (currentAccount != null)
    // MODIFIES: currentAccount (transactions list), payees list, categories list
    // EFFECTS: helps user with entering transaction details (date, payee, category,
    // comment)
    // creates new payee/category objects and adds them to the static lists if they
    // don't exist
    // tries to add final transaction to the current account, printing either
    // success or failure
    private static void addTransaction(double amount) {
        LocalDate date = getDateInput();

        System.out.println("Enter payee name: ");
        String payeeName = scanner.nextLine().trim();
        Payee payee = findOrCreatePayee(payeeName);

        System.out.println("Enter category name: ");
        String categoryName = scanner.nextLine().trim();
        Category category = findOrCreateCategory(categoryName);

        System.out.print("Enter comment (optional): ");
        String comment = scanner.nextLine().trim();

        Transaction transaction = new Transaction(date, amount, payee, category, comment);
        if (currentAccount.addTransaction(transaction)) {
            System.out.println("Transaction added successfully.");
        } else {
            System.out.println("Transaction declined. Reason: Insufficient funds to cover the withdrawal.");
        }
    }

    // REQUIRES: argument name is non-null
    // MODIFIES: list of payees
    // EFFECTS: returns payee object with name if found
    // if not found, creates a new payee with that name and adds to list
    private static Payee findOrCreatePayee(String name) {
        Payee payee = findPayee(name);
        if (payee == null) {
            payee = new Payee(name);
            finflow.getPayees().add(payee);
            System.out.println("New payee '" + name + "' added.");
        }
        return payee;
    }

    // REQUIRES: argument name is non-null
    // MODIFIES: list of categories
    // EFFECTS: returns category object with name if found
    // if not found, creates a new category with that name and adds to list
    private static Category findOrCreateCategory(String name) {
        Category category = findCategory(name);
        if (category == null) {
            category = new Category(name);
            finflow.getCategories().add(category);
            System.out.println("New category '" + name + "' added.");
        }
        return category;
    }

    // REQUIRES: currentAccount is initialized and has transactions
    // MODIFIES: currentAccount (transactions list)
    // EFFECTS: prompts user for index of transaction to delete
    // if valid transaction is selected, removes it from currentAccount
    public void deleteTransaction() {
        if (currentAccount.getTransactions().isEmpty()) {
            System.out.println("This account has no transactions to delete.");
            return;
        }

        displayTransactions(currentAccount);

        int indexToDelete = getValidTransactionIndex();

        if (indexToDelete == 0) {
            System.out.println("Deletion cancelled.");
            return;
        }

        Transaction transactionToRemove = currentAccount.getTransactions().get(indexToDelete - 1);
        currentAccount.deleteTransaction(transactionToRemove);
        System.out.println("Transaction deleted: " + transactionToRemove.getComment());

    }

    // REQUIRES: currentAccount must be initialised
    // MODIFIES: user's input
    // EFFECTS: prompts user until valid integer is received
    // returns index of transaction user wishes to delete or 0 if user chooses to
    // cancel deletion
    private int getValidTransactionIndex() {
        int indexToDelete = -1;
        int maxIndex = currentAccount.getTransactions().size();
        boolean inputValid = false;

        while (!inputValid) {
            System.out.println("Enter the number of the transaction to delete (or 0 to cancel): ");
            if (scanner.hasNextInt()) {
                indexToDelete = scanner.nextInt();
                scanner.nextLine();

                if (indexToDelete == 0) {
                    return 0;
                }
                if (indexToDelete > 0 && indexToDelete <= maxIndex) {
                    inputValid = true;
                } else {
                    System.out.println("Invalid number. Please enter a number between 1 and " + maxIndex + ".");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
        return indexToDelete;
    }

    // EFFECTS: prompts user for date (yyyy-mm-dd) or assings today's date if input
    // is invalid or empty
    // returns validated or default LocalDate object
    private static LocalDate getDateInput() {
        System.out.println("Enter date in the format (yyyy-mm-dd) or press Enter for today: ");
        String dateStr = scanner.nextLine().trim();

        if (dateStr.isEmpty()) {
            return LocalDate.now();
        }

        try {
            return LocalDate.parse(dateStr);
        } catch (Exception e) {
            System.out.println("Invalid date format. Proceeding with today's date.");
            return LocalDate.now();
        }
    }

    // MODIFIES: accounts list
    // EFFECTS: prompts for account name. If name is new,
    // a new account is created and added to the list, and a success message is
    // printed
    private static void addAccount() {
        System.out.print("Enter account name: ");
        String name = scanner.nextLine().trim();

        if (findAccount(name) != null) {
            System.out.println("Account '" + name + "' already exists.");
        } else {
            finflow.addAccount(new Account(name));
            System.out.println("Account '" + name + "' added.");
        }
    }

    // MODIFIES: currentAccount
    // EFFECTS: lists all existing accounts. Prompts user to enter a name and sets
    // currentaccount
    // to the matching account object if found. prints error if account is not
    // found.
    private static void selectAccount() {
        listAccounts();

        List<Account> accounts = finflow.getAccounts();
        if (accounts.isEmpty()) {
            return;
        }

        System.out.println("Enter account name to select: ");
        String name = scanner.nextLine().trim();
        Account account = findAccount(name);

        if (account != null) {
            currentAccount = account;
            System.out.println("Selected account: " + name);
        } else {
            System.out.println("Account not found.");
        }
    }

    // EFFECTS: prints list of all accounts with current balance, or message is the
    // list is empty
    private static void listAccounts() {
        List<Account> accounts = finflow.getAccounts();
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            System.out.println("\nAccounts:");
            for (int i = 0; i < accounts.size(); i++) {
                Account acc = accounts.get(i);
                System.out.printf("%d. %s (Balance: $%.2f)\n", i + 1, acc.getName(), acc.balance());
            }
        }
    }

    // MODIFIES: payees list
    // EFFECTS: prompts for payee name. if name is new, a new payee is created and
    // added to the list.
    private static void addPayee() {
        System.out.println("Enter payee name: ");
        String name = scanner.nextLine().trim();

        if (findPayee(name) != null) {
            System.out.println("Payee '" + name + "' already exists.");
        } else {
            finflow.getPayees().add(new Payee(name));
            System.out.println("Payee '" + name + "' added.");
        }
    }

    // EFFECTS: prints list of all payees, or message is the list is empty
    private static void listPayees() {
        List<Payee> payees = finflow.getPayees();
        if (payees.isEmpty()) {
            System.out.println("No payees found.");
        } else {
            System.out.println("\nPayees:");
            for (int i = 0; i < payees.size(); i++) {
                System.out.println((i + 1) + "." + payees.get(i));
            }
        }
    }

    // MODIFIES: categories list
    // EFFECTS: prompts for category name. if name is new, a new category is created
    // and added to the list
    private static void addCategory() {
        System.out.println("Enter category name: ");
        String name = scanner.nextLine().trim();

        if (findCategory(name) != null) {
            System.out.println("Category '" + name + "' already exists.");
        } else {
            finflow.getCategories().add(new Category(name));
            System.out.println("Category '" + name + "' added.");
        }
    }

    // EFFECTS: prints a list of all categories, or message if the list is empty
    private static void listCategories() {
        List<Category> categories = finflow.getCategories();
        if (categories.isEmpty()) {
            System.out.println("No categories found.");
        } else {
            System.out.println("\nCategories:");
            for (int i = 0; i < categories.size(); i++) {
                System.out.println((i + 1) + ". " + categories.get(i));
            }
        }
    }

    // REQUIRES: account must be selected (currentAccount != null)
    // EFFECTS: checks if account is selected. if yes, calls displayTransactions
    // helper to print list of transactions for current account.
    // then prints current account balance
    // prints error message if no account is selected or if account does not have
    // transactions
    private void listTransactions() {
        if (!checkAccountSelected()) {
            return;
        }

        if (currentAccount.getTransactions().isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            displayTransactions(currentAccount);
            System.out.printf("Current Balance: $%.2f\n", currentAccount.balance());
        }
    }

    // REQUIRES: account is not null
    // EFFECTS: prints list of all transactions contained within the given account
    // to console, using format: [Index]. [Transaction.ToString()]
    private void displayTransactions(Account account) {
        if (account.getTransactions().isEmpty()) {
            return;
        }

        System.out.println("\nTransactions for " + account.getName() + ":");
        for (int i = 0; i < account.getTransactions().size(); i++) {
            System.out.printf("%d. %s\n", (i + 1), account.getTransactions().get(i));
        }
    }

    // REQUIRES: account must be selected (currentAccount != null)
    // EFFECTS: prints current balance of selected account, or error message if no
    // account is selected.
    private static void showBalance() {
        if (!checkAccountSelected()) {
            return;
        }
        System.out.printf("Current Balance: $%.2f\n", currentAccount.balance());
    }

    // REQUIRES: account must be selected (currentAccount != null)
    // EFFECTS: generates and prints summary report of spending grouped by
    // month/year for current account
    private static void showMonthlyReport() {
        if (!checkAccountSelected()) {
            return;
        }

        ReportByMonth report = new ReportByMonth();
        report.generateReport(currentAccount);

        if (report.getMonthSpends().isEmpty()) {
            System.out.println("No monthly data available.");
        } else {
            System.out.println("\n=== Monthly Spending Report ===");
            for (MonthSpend ms : report.getMonthSpends()) {
                System.out.println(ms);
            }
        }
    }

    // REQUIRES: account must be selected (currentAccount != null)
    // EFFECTS: primpts user for month and year, generates report of spending
    // grouped by category
    // for specific month/year and prints results. Accounts for invalid input.
    private static void showCategoryReport() {
        if (!checkAccountSelected()) {
            return;
        }

        int month = getValidatedIntInput("Enter month (1-12): ");
        if (month == -1) {
            return;
        }

        if (month < 1 || month > 12) {
            System.out.println("Invalid month. Month must be between 1 and 12.");
            return;
        }

        int year = getValidatedIntInput("Enter year (example: 1991): ");
        if (year == -1) {
            return;
        }

        ReportByCategory report = new ReportByCategory();
        report.generateReport(currentAccount, month, year);

        displayCategoryReportResults(report, month, year);
    }

    // REQUIRES: report must be a non-null ReportByCategory object, month integer
    // between 1 and 12, year valid integer
    // EFFECTS: if report.getCategorySpends() empty, prints "No data"
    // otherwise prints report header with necessary info
    private static void displayCategoryReportResults(ReportByCategory report, int month, int year) {

        if (report.getCategorySpends().isEmpty()) {
            System.out.println("No category data available for the specified month.");
        } else {
            String[] monthNames = { "", "January", "February", "March", "April", "May", "June", "July", "August",
                    "September", "October", "November", "December" };
            System.out.println("\n=== Category Spending Report for " + monthNames[month] + " " + year + " ===");
            for (CategorySpend cs : report.getCategorySpends()) {
                System.out.println(cs);
            }

        }
    }

    // REQUIRES: prompt is a non-null string
    // EFFECTS: diplay prompt to user
    // tries to parse user's input as integer
    // returns valid integer if success, -1 otherwise
    private static int getValidatedIntInput(String prompt) {
        System.out.println(prompt);
        String input = scanner.nextLine().trim();

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return -1;
        }
    }

    // EFFECTS: returns true if currentaccount is not null, otherwise prints error
    // message and returns false
    private static boolean checkAccountSelected() {
        if (currentAccount == null) {
            System.out.println("Please select an account first (a/s).");
            return false;
        }
        return true;
    }

    // EFFECTS: searches accounts list (does not take into account
    // lowercase/uppercase cases) and returns the matching account object or null if
    // not found
    private static Account findAccount(String name) {
        for (Account a : finflow.getAccounts()) {
            if (a.getName().equalsIgnoreCase(name)) {
                return a;
            }
        }
        return null;
    }

    // EFFECTS: searches payees list (does not take into account lowercase/uppercase
    // cases) and returns the matching payee object or null if not found
    private static Payee findPayee(String name) {
        for (Payee p : finflow.getPayees()) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    // EFFECTS: searches categories list (does not take into account
    // lowercase/uppercase cases) and returns the matching category object or null
    // if not found
    private static Category findCategory(String name) {
        for (Category c : finflow.getCategories()) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    // MODIFIES: JSON_STORE file
    // EFFECTS: saves the current Finflow state (accounts, payees, categories) to
    // file
    private static void saveFinflow() {
        JsonWriter writer = new JsonWriter(JSON_STORE);
        try {
            writer.open();
            writer.write(finflow);
            writer.close();
            System.out.println("Successfully saved current state to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Error: Unable to write to file " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads Finflow state (accounts, payees, categories) from file
    private static void loadFinflow() {
        JsonReader reader = new JsonReader(JSON_STORE);
        try {
            finflow = reader.read();
            currentAccount = null;
            System.out.println("Successfully loaded state from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Error: Unable to read from file " + JSON_STORE + ". Starting with empty data.");
        }
    }
}
