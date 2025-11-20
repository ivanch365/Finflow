package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class ReportByCategoryTest {

    private ReportByCategory testReport;
    private Account testAccount;
    private Payee payee;
    private Category food;
    private Category transport;
    private Category income;
    private Category unspentCategory;
    private final int month = 1;
    private final int year = 2025;

    private Transaction wrongMonthTransaction;
    private Transaction wrongYearTransaction;

    @BeforeEach
    void runBefore() {
        testReport = new ReportByCategory();
        testAccount = new Account("Test Account");
        payee = new Payee("Store");
        food = new Category("Food");
        transport = new Category("Transport");
        income = new Category("Income");
        unspentCategory = new Category("Entertainment");

        LocalDate dateInMonth = LocalDate.of(year, month, 15);
        LocalDate dateOutOfMonth = LocalDate.of(2024, 12, 10);
        wrongMonthTransaction = new Transaction(dateOutOfMonth, -100.00, payee, food, "Old food Dec");

        LocalDate dateSameMonthWrongYear = LocalDate.of(2024, month,5);
        wrongYearTransaction = new Transaction(dateSameMonthWrongYear, -10.00, payee, food, "Old Jan food");

        testAccount.addTransaction(wrongYearTransaction);
        testAccount.addTransaction(wrongMonthTransaction);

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
    void testFindCategorySpendNotFound() {
        testReport.generateReport(testAccount, month, year);
        List<CategorySpend> report = testReport.getCategorySpends();

        assertNull(findCategorySpend(report, unspentCategory));

        List<CategorySpend> emptyReport = new ArrayList<>();
        assertNull(findCategorySpend(emptyReport, food));
    }

    @Test
    void testGenerateReportExcludesWrongMonth() {
        Account tempAccount = new Account("temp");
        tempAccount.addTransaction(wrongMonthTransaction);

        ReportByCategory tempReport = new ReportByCategory();
        tempReport.generateReport(tempAccount, month, year);

        assertTrue(tempReport.getCategorySpends().isEmpty());
    }

    @Test
    void testGenerateReportExcludesWrongYear() {
        Category testCat = new Category("Test");
        Payee testPayee = new Payee("Test");

        Account tempAccount = new Account("temp");

        LocalDate dateWrongYear = LocalDate.of(2024,month,1);
        Transaction tx = new Transaction(dateWrongYear, -1.00, testPayee, testCat, "Wrong year tx");
        tempAccount.addTransaction(tx);

        ReportByCategory tempReport = new ReportByCategory();
        tempReport.generateReport(tempAccount, month, year);

        assertTrue(tempReport.getCategorySpends().isEmpty());


    }

    @Test
    void testGenerateReportExcludesByMonth() {
        Account account = new Account("Month Excl");
        Category cat = new Category("Test");

        LocalDate wrongMonthDate = LocalDate.of(year, 2,1);
        account.addTransaction(new Transaction(wrongMonthDate, -1.00, payee, cat, "Feb 2025"));

        testReport.generateReport(account, month, year);

        assertTrue(testReport.getCategorySpends().isEmpty());
    }

    @Test
    void testGenerateReportExcludesByYear() {
        Account account = new Account("Month Excl");
        Category cat = new Category("Test");

        LocalDate wrongYearDate = LocalDate.of(2024, month,1);
        account.addTransaction(new Transaction(wrongYearDate, -1.00, payee, cat, "Jan 2024"));

        testReport.generateReport(account, month, year);

        assertTrue(testReport.getCategorySpends().isEmpty());
    }

    @Test
    void testGenerateReportDateExclusions() {
        Account account = new Account("Exclusion Check");
        Category cat = new Category("Test");

        LocalDate wrongMonthDate = LocalDate.of(year,2,1);
        account.addTransaction(new Transaction(wrongMonthDate, -1.00, payee, cat, "Feb 2025"));

        LocalDate wrongYearDate = LocalDate.of(2024, month,1);
        account.addTransaction(new Transaction(wrongYearDate, -1.00, payee, cat, "Jan 2024"));

        testReport.generateReport(account, month, year);
        
        assertTrue(testReport.getCategorySpends().isEmpty());


    }

    @Test
    void testGenerateReportCorrectMonthAndYear() {
        testReport.generateReport(testAccount, month, year);

        assertEquals(3, testReport.getCategorySpends().size());
    }

    @Test
    void testGenerateReportCorrectAggregate() {
        testReport.generateReport(testAccount, month, year);

        List<CategorySpend> report = testReport.getCategorySpends();

        CategorySpend foodSpend = findCategorySpend(report, food);
        CategorySpend transportSpend = findCategorySpend(report, transport);

        assertNotNull(foodSpend);
        assertEquals(-75.00, foodSpend.getTotal());

        assertNotNull(transportSpend);
        assertEquals(-75.00, transportSpend.getTotal());

    }

    @Test
    void testGenerateReportNoTransactionsForDate() {
        testReport.generateReport(testAccount, 5, 2025);
        assertTrue(testReport.getCategorySpends().isEmpty());

    }

    @Test
    void testGenerateReportClearsPreviousData() {
        testReport.generateReport(testAccount, month, year);
        assertEquals(3, testReport.getCategorySpends().size());

        testReport.generateReport(testAccount, 5, 2025);

        assertTrue(testReport.getCategorySpends().isEmpty());
    }

    @Test
    void testGenerateReportCoversYear() {
        ReportByCategory report = new ReportByCategory();
        Account account = new Account("Coverage acc");
        Payee payee = new Payee("Coverage payee");
        Category category = new Category("Coverage category");

        LocalDate wrongYearDate = LocalDate.of(2024, month,10);
        Transaction tx = new Transaction(wrongYearDate, -20.00, payee, category, "Wrong year tx");
        account.addTransaction(tx);

        report.generateReport(account, month, year);

        assertTrue(report.getCategorySpends().isEmpty());
    }

}
