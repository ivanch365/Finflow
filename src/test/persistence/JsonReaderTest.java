package persistence;

import model.Account;
import model.Transaction;
import model.Finflow;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/errorFinflowFile.json");
        try {
            Finflow f = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // expected
        }
    }

    @Test
    void testReaderEmptyFinflow() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyFinflow.json");
        try {
            Finflow f = reader.read();
            assertEquals(0, f.getAccounts().size());
            assertEquals(0, f.getPayees().size());
            assertEquals(0, f.getCategories().size());
        } catch (IOException e) {
            fail("Could not read from file: " + e.getMessage());
        }
    }

    @Test
    void testReaderGeneralFinflow() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralFinflow.json");
        try {
            Finflow f = reader.read();

            checkAccounts(f);
            checkPayees(f);
            checkCategories(f);
            checkTransactions(f);

        } catch (IOException e) {
            fail("Could not read from file: " + e.getMessage());
        }
    }

    private void checkAccounts(Finflow f) {
        List<Account> accounts = f.getAccounts();
        assertEquals(2, accounts.size());
        checkAccount("Chequing", 1, accounts.get(0));
        checkAccount("Savings", 1, accounts.get(1));
    }

    private void checkPayees(Finflow f) {
        assertEquals(3, f.getPayees().size());
        checkPayee("Landlord", f.getPayees().get(0));
        checkPayee("Starbucks", f.getPayees().get(1));
        checkPayee("Work", f.getPayees().get(2));
    }

    private void checkCategories(Finflow f) {
        assertEquals(3, f.getCategories().size());
        checkCategory("Rent", f.getCategories().get(0));
        checkCategory("Food", f.getCategories().get(1));
        checkCategory("Salary", f.getCategories().get(2));
    }

    private void checkTransactions(Finflow f) {
        Account chequing = f.getAccounts().get(0);
        Transaction t1 = chequing.getTransactions().get(0);
        checkTransaction(LocalDate.of(2023, 10,15), -1500.00, "Landlord", "Rent", "Monthly rent", t1);

        Account savings = f.getAccounts().get(1);
        Transaction t2 = savings.getTransactions().get(0);
        checkTransaction(LocalDate.of(2023, 10,1), 3000.00, "Work", "Salary", "Paycheck", t2);
    }
}
