package model;

import model.Transaction;
import model.Payee;
import model.Category;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class TransactionTest {

    private LocalDate date1;
    private Payee payee1;
    private Category category1;
    private Transaction testTransaction;

    @BeforeEach
    void runBefore() {
        date1 = LocalDate.of(2025, 10,4);
        payee1 = new Payee("Walmart");
        category1 = new Category("Groceries");
        testTransaction = new Transaction(date1, -50.75, payee1, category1, "Shopping");

    }

    @Test
    void testConstructor() {
        assertEquals(date1, testTransaction.getDate());
        assertEquals(-50.75, testTransaction.getAmount());
        assertEquals(payee1, testTransaction.getPayee());
        assertEquals(category1, testTransaction.getCategory());
        assertEquals("Shopping", testTransaction.getComment());
    }

    @Test
    void testGetMonth() {
        LocalDate date = LocalDate.of(2025, 3, 20);
        Transaction transaction = new Transaction(date, -25.0, payee1, category1, "");

        assertEquals(3, transaction.getMonth());

    }

    @Test
    void testGetYear() {
        LocalDate date = LocalDate.of(2024, 12, 31);
        Transaction transaction = new Transaction(date, -10.0, payee1, category1, "");

        assertEquals(2024, transaction.getYear());
    }

    @Test
    void testDifferentMonths() {
        Payee tempPayee = new Payee("Store");
        Category tempCategory = new Category("Other");

        Transaction jan = new Transaction(LocalDate.of(2025, 1,15), -10.0, tempPayee, tempCategory, "");
        Transaction dec = new Transaction(LocalDate.of(2025, 12,20), -20.0, tempPayee, tempCategory, "");

        assertEquals(1, jan.getMonth());
        assertEquals(12, dec.getMonth());

    }

    @Test
    void testPositiveAmount() {
        Transaction transaction = new Transaction(LocalDate.now(), 2000.0, payee1, category1, "Salary");
        assertEquals(2000.0, transaction.getAmount());

    }

    @Test
    void testNegativeAmount() {
        Transaction transaction = new Transaction(LocalDate.now(), -45.50, payee1, category1, "Lunch");
        assertEquals(-45.50, transaction.getAmount());

    }

    @Test
    void testZeroAmount() {
        Transaction transaction = new Transaction(LocalDate.now(), 0.0, payee1, category1, "Zero transaction");
        assertEquals(0.0, transaction.getAmount());

    }

    @Test
    void testEmptyComment() {
        Transaction transaction = new Transaction(LocalDate.now(), -10.0, payee1, category1, "");
        assertEquals("", transaction.getComment());

    }

    @Test
    void testToString() {
        LocalDate date = LocalDate.of(2025, 10, 4);
        Payee payee = new Payee("Amazon");
        Category category = new Category("Electronics");
        Transaction transaction = new Transaction(date, -300.0, payee, category, "New headphones");

        String result = transaction.toString();

        assertTrue(result.contains("2025-10-04"));
        assertTrue(result.contains("-300.0"));
        assertTrue(result.contains("Amazon"));
        assertTrue(result.contains("Electronics"));
         assertTrue(result.contains("New headphones"));


    }

}
