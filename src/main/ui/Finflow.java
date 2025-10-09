package ui;

import model.Account;
import model.Transaction;
import model.Payee;
import model.Category;
import model.Categories;
import model.Accounts;
import model.Payees;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.ArrayList;


public class Finflow {
    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<Account> accounts = new ArrayList<>();
    private static ArrayList<Payee> payees = new ArrayList<>();
    private static ArrayList<Category> categories = new ArrayList<>();
    private static Account currentAccount = null;

    public static void main(String[] args) {
        System.out.println("=== Finflow - your Personal Finance Tracker ===");
        System.out.println("Welcome!");

        boolean running = true;
        while (running) {
            displayMenu();
            String command = scanner.nextLine().trim().toLowerCase();

            switch (command) {
                case "e" -> addExpense();
                case "d" -> addDeposit();
                case "m/r" -> showMonthlyReport();
                case "c/r" -> showCategoryReport();
                case "a/a" -> addAccount();
                case "a/s" -> selectAccount();
                case "a/l" -> listAccounts();
                case "p/a" -> addPayee();
                case "p/l" -> listPayees();
                case "cat/a" -> addCategory();
                case "cat/l" -> listCategories();
                case "t/l" -> listTransactions();
                case "b" -> showBalance();
                case "h" -> showHelp();
                case "q" -> {
                    running = false;
                    System.out.println("Thank you for using Finflow! See you soon.");
                }
                default -> System.out.println("Unknown command. Type 'h' to view all available commands.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("----------------------");
        if (currentAccount != null) {
            System.out.printf("Current Account: %s (Balance: $%.2f)\n",
            currentAccount.getName(), currentAccount.balance());
        } else {
            System.out.println("No account selected. Use 'a' to create or 'a/s' to select.");
        }
        System.out.println("Enter command (h for help): ");
    }

    private static void showHelp() {
        System.out.println("\n=== Available Commands ===");
        System.out.println("e       - Add expense");
        System.out.println("d       - Add deposit");
        System.out.println("m/r     - Monthly spending report");
        System.out.println("c/r     - Category spending report");
        System.out.println("a/a     - Add new account");
        System.out.println("a/s     - Select account");
        System.out.println("a/l     - List all accounts");
        System.out.println("p/a     - Add new payee");
        System.out.println("p/l     - List all payees");
        System.out.println("cat/a   - Add new category");
        System.out.println("cat/l   - List all categories");
        System.out.println("t/l     - List all transactions");
        System.out.println("b       - Show current balance");
        System.out.println("h       - Show help menu");
        System.out.println("q       - Quit program");

    }

    
}


