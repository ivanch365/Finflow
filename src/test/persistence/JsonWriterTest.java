package persistence;

import model.Account;
import model.Category;
import model.Payee;
import model.Transaction;
import model.Finflow;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my/illegal:fileName.json");
            writer.open();
            fail("IOException was expected.");
        } catch (IOException e) {
            // expected
        }

    }

    @Test
    void testWriterEmptyFinflow() {
        try {
            Finflow f = new Finflow();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyFinflow.json");
            writer.open();
            writer.write(f);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyFinflow.json");
            f = reader.read();
            assertEquals(0, f.getAccounts().size());
            assertEquals(0, f.getPayees().size());
            assertEquals(0, f.getCategories().size());

        } catch (IOException e) {
            fail("Exception should not have been thrown" + e.getMessage());
        }
    }

    @Test
    void testWriterGeneralFinflow() {
        Finflow originalFinflow = new Finflow();
        try {
            
            setupAndWriteFinflow(originalFinflow);

            JsonReader reader = new JsonReader("./data/testWriterGeneralFinflow.json");
            Finflow loadedFinflow = reader.read();

            checkLoadedAccounts(loadedFinflow);
            checkLoadedTransactions(loadedFinflow);

        } catch (IOException e) {
            fail("Exception should not have been thrown:" + e.getMessage());
        }
    }

    private void setupAndWriteFinflow(Finflow f) throws IOException {
        Account acc1 = new Account("Chequing");
        Account acc2 = new Account("Credit Card");
        Payee p1 = new Payee("Groceries");
        Category c1 = new Category("Food");

        f.addAccount(acc1);
        f.addAccount(acc2);
        f.addPayee(p1);
        f.addCategory(c1);

        Transaction t0deposit = new Transaction(LocalDate.of(2023, 11, 1), 100.00, p1, c1, "Initial Deposit");
        acc1.getTransactions().add(t0deposit);

        Transaction t1withdrawal = new Transaction(LocalDate.of(2023, 11, 20), -55.50, p1, c1, "Weekly shopping");
        acc1.getTransactions().add(t1withdrawal);

        Transaction t2payment = new Transaction(LocalDate.of(2023, 10, 1), 50.00, p1, c1, "Credit card payment");
        acc2.getTransactions().add(t2payment);

        JsonWriter writer = new JsonWriter("./data/testWriterGeneralFinflow.json");
        writer.open();
        writer.write(f);
        writer.close();
    }

    private void checkLoadedAccounts(Finflow loadedFinflow) {
        List<Account> accounts = loadedFinflow.getAccounts();
        assertEquals(2, accounts.size());
        checkAccount("Chequing", 2, accounts.get(0));
        checkAccount("Credit Card", 1, accounts.get(1));
    }

    private void checkLoadedTransactions(Finflow loadedFinflow) {
        List<Account> accounts = loadedFinflow.getAccounts();

        Transaction t1Loaded = accounts.get(0).getTransactions().get(1);
        checkTransaction(LocalDate.of(2023, 11, 20), -55.50, "Groceries", "Food", "Weekly shopping", t1Loaded);

        Transaction t0Loaded = accounts.get(0).getTransactions().get(0);
        checkTransaction(LocalDate.of(2023, 11, 1), 100.00, "Groceries", "Food", "Initial Deposit", t0Loaded);

    }

}
