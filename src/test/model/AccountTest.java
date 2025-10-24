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

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class AccountTest {

    private Account testAccount;
    private static final String ACCOUNT_NAME = "Checking";
    private LocalDate testDate;

    private Transaction t1;
    private Transaction t2;
    private Transaction t3;
    private Transaction initialDeposit;

    private Account sameNameAccount;
    private Account differentNameAccount;
    private Account sameNameDifferentCase;

    @BeforeEach
    void runBefore() {
        testAccount = new Account(ACCOUNT_NAME);
        testDate = LocalDate.now();

        Payee storePayee = new Payee("Store");
        Category foodCategory = new Category("Food");
        Category gasCategory = new Category("Gas");
        Category incomeCategory = new Category("Income");
        Payee employerPayee = new Payee("Employer");

        initialDeposit = new Transaction(testDate, 100.0, employerPayee, incomeCategory, "Initial balance");

        t1 = new Transaction(testDate, -25.0, storePayee, foodCategory, "Groceries");
        t2 = new Transaction(testDate, -30.0, storePayee, gasCategory, "Fuel");
        t3 = new Transaction(testDate, 100.0, employerPayee, incomeCategory, "Wage");

        sameNameAccount = new Account(ACCOUNT_NAME);
        differentNameAccount = new Account("Savings");
        sameNameDifferentCase = new Account("checking");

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
        testAccount.addTransaction(initialDeposit);
        testAccount.addTransaction(t1);

        assertEquals(2, testAccount.getTransactions().size());
        assertEquals(75.0, testAccount.balance());
        assertEquals(t1, testAccount.getTransactions().get(1));
    }

    @Test
    void testAddMultipleTransactions() {
        testAccount.addTransaction(initialDeposit);
        testAccount.addTransaction(t1);
        testAccount.addTransaction(t2);
        testAccount.addTransaction(t3);

        assertEquals(4, testAccount.getTransactions().size());

        assertEquals(145.0, testAccount.balance());
    }

    @Test
    void testDeleteTransaction() {
        testAccount.addTransaction(initialDeposit);
        testAccount.addTransaction(t1);
        testAccount.addTransaction(t2);
        testAccount.deleteTransaction(t1);

        assertEquals(2, testAccount.getTransactions().size());
        assertEquals(70.0, testAccount.balance());
        assertEquals(t2, testAccount.getTransactions().get(1));
    }

    @Test
    void testDeleteNonExistentTransaction() {
        testAccount.addTransaction(initialDeposit);
        testAccount.addTransaction(t1);
        Transaction nonExistent = new Transaction(testDate, 999.0, new Payee("Unknown"), new Category("Miscellaneous"), "");

        testAccount.deleteTransaction(nonExistent);

        assertEquals(2, testAccount.getTransactions().size());
        assertEquals(75.0, testAccount.balance());
    
    }

    @Test
    void testGetTransactions() {
        testAccount.addTransaction(initialDeposit);
        testAccount.addTransaction(t1);
        testAccount.addTransaction(t2);

        List<Transaction> transactions = testAccount.getTransactions();

        assertEquals(3, transactions.size());

        assertTrue(transactions.contains(initialDeposit));
        assertTrue(transactions.contains(t1));
        assertTrue(transactions.contains(t2));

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

    @Test
    void testToString() {
        assertEquals(ACCOUNT_NAME, testAccount.toString());
    }

    @Test
    void testEquals_SameReference() {
        assertTrue(testAccount.equals(testAccount));
    }

    @Test
    void testEquals_SameNameSameCase() {
        assertTrue(testAccount.equals(sameNameAccount));
    }

    @Test
    void testEquals_NullObj() {
        assertFalse(testAccount.equals(null));
    }

    @Test
    void testEquals_DifferentClass() {
        assertFalse(testAccount.equals("Not an Account"));
    }

    @Test
    void testEquals_DifferentName() {
        assertFalse(testAccount.equals(differentNameAccount));
    }

    @Test
    void testEquals_SameNameDifferentCase_CaseSens() {
        assertFalse(testAccount.equals(sameNameDifferentCase));
    }
}

