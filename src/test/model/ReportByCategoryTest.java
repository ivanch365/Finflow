package model;

import model.Account;
import model.Transaction;
import model.Payee;
import model.Category;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class ReportByCategoryTest {

    private ReportByCategory testReport;
    private Account testAccount;
    private Payee payee;
    private Category food, transport, income;
    private final int MONTH = 1;
    private final int YEAR = 2025;

    @BeforeEach
    void runBefore() {
        testReport = new ReportByCategory();
        testAccount = new Account("Test Account");
        payee = new Payee("Store");
        food = new Category("Food");
        transport = new Category("Transport");
        income = new Category("Income");

        LocalDate dateInMonth = LocalDate.of(YEAR, MONTH, 15);
        LocalDate dateOutOfMonth = LocalDate.of(2024, 12, 10);

        testAccount.addTransaction(new Transaction(dateInMonth, 500.00, payee, income, "Initial"));

        testAccount.addTransaction(new Transaction(dateInMonth, -50.00, payee, food, "Groceries 1"));
        testAccount.addTransaction(new Transaction(dateInMonth, -75.00, payee, transport, "Gas 1"));
        testAccount.addTransaction(new Transaction(dateInMonth, -25.00, payee, food, "Groceries 2"));

        testAccount.addTransaction(new Transaction(dateOutOfMonth, -100.00, payee, food, "Old Food"));
        testAccount.addTransaction(new Transaction(dateOutOfMonth, -50.00, payee, transport, "Old Gas"));

    }

    // EFFECTS: searches given report list for a CategorySpend object that matches specified category.
    //          returns first matching category object found, null if entry does not exist
    private CategorySpend findCategorySpend(List<CategorySpend> report, Category category) {
        for (CategorySpend cs: report) {
            if (cs.getCategory().equals(category)) {
                return cs;
            }
        }
        return null;
    }

    @Test
    void testConstructor() {
        assertTrue(testReport.getCategorySpends().isEmpty());
    }

    @Test
    void testGenerateReport_CorrectDateFiltering() {
        testReport.generateReport(testAccount, MONTH, YEAR);

        assertEquals(3, testReport.getCategorySpends().size());
    }

    @Test
    void testGenerateReport_CorrectAggregation() {
        testReport.generateReport(testAccount, MONTH, YEAR);

        List<CategorySpend> report = testReport.getCategorySpends();

        CategorySpend foodSpend = findCategorySpend(report, food);
        CategorySpend transportSpend = findCategorySpend(report, transport);

        assertNotNull(foodSpend);
        assertEquals(-75.00, foodSpend.getTotal());

        assertNotNull(transportSpend);
        assertEquals(-75.00, transportSpend.getTotal());

    }

    @Test
    void testGenerateReport_NoTransactionsForDate() {
        testReport.generateReport(testAccount, 5, 2025);
        assertTrue(testReport.getCategorySpends().isEmpty());

    }

    @Test
    void testGenerateReport_ClearsPreviousData() {
        testReport.generateReport(testAccount, MONTH, YEAR);
        assertEquals(3, testReport.getCategorySpends().size());

        testReport.generateReport(testAccount, 5, 2025);

        assertTrue(testReport.getCategorySpends().isEmpty());
    }

}
