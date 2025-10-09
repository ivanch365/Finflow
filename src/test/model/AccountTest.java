package model;

import model.Account;
import model.Transaction;
import model.Payee;
import model.Category;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AccountTest {

    private Account testAccount;
    private static final String ACCOUNT_NAME = "Checking";
    private LocalDate testDate;

    private Transaction t1;
    private Transaction t2;
    private Transaction t3;

    @BeforeEach
    void runBefore() {
        testAccount = new Account(ACCOUNT_NAME);
        testDate = LocalDate.now();

        Payee storePayee = new Payee("Store");
        Category foodCategory = new Category("Food");
        Category gasCategory = new Category("Gas");
        Category incomeCategory = new Category("Income");
        Payee employerPayee = new Payee("Employer");

        t1 = new Transaction(testDate, -25.0, storePayee, foodCategory, "Groceries");
        t2 = new Transaction(testDate, -30.0, storePayee, gasCategory, "Fuel");
        t3 = new Transaction(testDate, 100.0, employerPayee, incomeCategory, "Wage");

    }

    @Test
    void testConstructor() {
        assertEquals(ACCOUNT_NAME, testAccount.getName());
        assertEquals(0.0, testAccount.balance());
        assertTrue(testAccount.getTransactions().isEmpty());
    }

    @Test
    void testGetName() {
        assertEquals(ACCOUNT_NAME, testAccount.getName());
    }

    @Test
    void testAddTransaction() {
        testAccount.addTransaction(t1);

        assertEquals(1, testAccount.getTransactions().size());
        assertEquals(-25.0, testAccount.balance());
        assertEquals(t1, testAccount.getTransactions().get(0));
    }

    @Test
    void testAddMultipleTransactions() {
        testAccount.addTransaction(t1);
        testAccount.addTransaction(t2);
        testAccount.addTransaction(t3);

        assertEquals(3, testAccount.getTransactions().size());

        assertEquals(45.0, testAccount.balance());
    }

    @Test
    void testDeleteTransaction() {
        testAccount.addTransaction(t1);
        testAccount.addTransaction(t2);
        testAccount.deleteTransaction(t1);

        assertEquals(1, testAccount.getTransactions().size());
        assertEquals(-30.0, testAccount.balance());
        assertEquals(t2, testAccount.getTransactions().get(0));
    }

    @Test
    void testDeleteNonExistentTransaction() {
        testAccount.addTransaction(t1);
        Transaction nonExistent = new Transaction(testDate, 999.0, new Payee("Unknown"), new Category("Miscellaneous"), "");

        testAccount.deleteTransaction(nonExistent);

        assertEquals(1, testAccount.getTransactions().size());
        assertEquals(-25.0, testAccount.balance());
    
    }

    @Test
    void testGetTransactions() {
        testAccount.addTransaction(t1);
        testAccount.addTransaction(t2);

        List<Transaction> transactions = testAccount.getTransactions();

        assertEquals(2, transactions.size());
        assertTrue(transactions.contains(t1) && transactions.contains(t2));
    }

    @Test
    void testInitialBalance() {
        assertEquals(0.0, testAccount.balance());
    }

    @Test
    void testBalanceAfterAllDeletions() {
        testAccount.addTransaction(t1);
        testAccount.addTransaction(t2);
        testAccount.deleteTransaction(t1);
        testAccount.deleteTransaction(t2);

        assertEquals(0, testAccount.getTransactions().size());
        assertEquals(0.0, testAccount.balance());
    }

    @Test
    void testAddTransaction_InsufficientFunds() {
        Transaction deposit = new Transaction(testDate, 50.0, t3.getPayee(), t3.getCategory(), "Initial Deposit");
        testAccount.addTransaction(deposit);

        assertEquals(1, testAccount.getTransactions().size());
        assertEquals(50.0, testAccount.balance());

        Transaction overfundAttempt = new Transaction(testDate, -51.0, t1.getPayee(), t1.getCategory(), "Attempt to withdraw more that available");
        testAccount.addTransaction(overfundAttempt);

        assertEquals(1, testAccount.getTransactions().size());

        assertEquals(50.0, testAccount.balance());

    }
}

