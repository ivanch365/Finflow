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

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class ReportByMonthTest {

    private ReportByMonth testReport;
    private Account testAccount;
    private LocalDate date1, date2;
    private Payee payee;
    private Category category;

    @BeforeEach
    void runBefore() {
        testReport = new ReportByMonth();
        testAccount = new Account("Test Account");
        date1 = LocalDate.of(2025, 1, 15);
        date2 = LocalDate.of(2025, 2, 10);
        payee = new Payee("Test Payee");
        category = new Category("Test Category");

        testAccount.addTransaction(new Transaction(date1, 1000.00, payee, category, "Initial"));

        testAccount.addTransaction(new Transaction(date1, -50.00, payee, category, "Jan 1"));
        testAccount.addTransaction(new Transaction(date1, -25.00, payee, category, "Jan 2"));

        testAccount.addTransaction(new Transaction(date2, -100.00, payee, category, "Feb 2"));
        testAccount.addTransaction(new Transaction(date2, 20.00, payee, category, "Feb 2"));

        testAccount.addTransaction(new Transaction(LocalDate.of(2024,1,5), -10.00, payee, category, "Old Jan"));

    }

    // EFFECTS: searches given report list for a MonthSpend object that matches specified month and year.
    //          returns first matching monthspend object found, null if entry does not exist
    private MonthSpend findMonthSpend(List<MonthSpend> report, int month, int year) {
        for (MonthSpend ms: report) {
            if (ms.getMonth() == month && ms.getYear() == year) {
                return ms;
            }
        }
        return null;
    }

    @Test
    void testConstructor() {
        assertTrue(testReport.getMonthSpends().isEmpty());
    }

    @Test
    void testFindMonthSpend_NotFound() {
        testReport.generateReport(testAccount);
        List<MonthSpend> report = testReport.getMonthSpends();

        assertNull(findMonthSpend(report, 3, 2025));

        List<MonthSpend> emptyReport = new ArrayList<>();
        assertNull(findMonthSpend(emptyReport, 1, 2025));
    }

    @Test
    void testGenerateReport_CorrectNumberOfMonths() {
        testReport.generateReport(testAccount);
        assertEquals(3, testReport.getMonthSpends().size());
    }

    @Test
    void testGenerateReport_CorrectAmounts() {
        testReport.generateReport(testAccount);

        List<MonthSpend> report = testReport.getMonthSpends();

        MonthSpend jan2025 = findMonthSpend(report, 1, 2025);
        MonthSpend feb2025 = findMonthSpend(report, 2, 2025);
        MonthSpend jan2024 = findMonthSpend(report, 1, 2024);

        assertNotNull(jan2025);
        assertEquals(925.00, jan2025.getTotal());

        assertNotNull(feb2025);
        assertEquals(-80.00, feb2025.getTotal());

        assertNotNull(jan2024);
        assertEquals(-10.00, jan2024.getTotal());
        

    }

    @Test
    void testGenerateReport_NoTransactions() {
        Account emptyAccount = new Account("Empty");
        testReport.generateReport(emptyAccount);
        assertTrue(testReport.getMonthSpends().isEmpty());
    }

    @Test
    void testGenerateReport_ClearsPreviousData() {
        testReport.generateReport(testAccount);
        assertEquals(3, testReport.getMonthSpends().size());

        testAccount.addTransaction(new Transaction(LocalDate.of(2025,3,1), -1.00, payee, category, "New month"));

        testReport.generateReport(testAccount);

        assertEquals(4, testReport.getMonthSpends().size());

    }

}
