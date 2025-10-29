package persistence;

import model.Account;
import model.Category;
import model.Payee;
import model.Transaction;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class JsonTest {

    protected void checkPayee(String name, Payee payee) {
        assertEquals(name, payee.getName());
    }

    protected void checkCategory(String name, Category category) {
        assertEquals(name, category.getName());
    }

    protected void checkTransaction(LocalDate date, double amount, String payeeName, String categoryName,
            String comment, Transaction transaction) {
        assertEquals(date, transaction.getDate());
        assertEquals(amount, transaction.getAmount());
        assertEquals(comment, transaction.getComment());

        assertEquals(payeeName, transaction.getPayee().getName());
        assertEquals(categoryName, transaction.getCategory().getName());

    }

    protected void checkAccount(String name, int expectedTransactions, Account account) {
        assertEquals(name, account.getName());
        assertEquals(expectedTransactions, account.getTransactions().size());
    }
}
