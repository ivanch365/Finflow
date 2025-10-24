package model;

import model.Account;
import model.Accounts;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class AccountsTest {

    private Accounts testAccounts;

    private static final String CHECKING = "Checking";
    private static final String SAVINGS = "Savings";
    private static final String CREDIT = "Credit Card";

    @BeforeEach
    void runBefore() {
        testAccounts = new Accounts();
    }

    @Test
    void testConstructor() {
        assertEquals(0, testAccounts.size());
        assertTrue(testAccounts.getAll().isEmpty());
    }

    @Test
    void testAddAccount() {
        testAccounts.addAccount(CHECKING);

        assertEquals(1, testAccounts.size());
        assertEquals(CHECKING, testAccounts.at(0).getName());
    }

    @Test
    void testAddMultipleAccounts() {
        testAccounts.addAccount(CHECKING);
        testAccounts.addAccount(SAVINGS);

        assertEquals(2, testAccounts.size());
        assertEquals(CHECKING, testAccounts.at(0).getName());
        assertEquals(SAVINGS, testAccounts.at(1).getName());
    }

    @Test
    void testAddDuplicateAccount_SameCase() {
        testAccounts.addAccount(CHECKING);
        testAccounts.addAccount(CHECKING);

        assertEquals(1, testAccounts.size());
        assertEquals(CHECKING, testAccounts.at(0).getName());
    }

    @Test
    void testAddDuplicateAccount_DifferentCase() {
        testAccounts.addAccount(CHECKING);
        testAccounts.addAccount("checking");

        assertEquals(1, testAccounts.size());
        assertEquals(CHECKING, testAccounts.at(0).getName());
    }

    @Test
    void testDeleteAccount() {
        testAccounts.addAccount(CHECKING);
        testAccounts.addAccount(SAVINGS);
        testAccounts.deleteAccount(CHECKING);

        assertEquals(1, testAccounts.size());
        assertEquals(SAVINGS, testAccounts.at(0).getName());
    }

    @Test
    void testDeleteNonExistentAccount() {
        testAccounts.addAccount(CHECKING);
        testAccounts.deleteAccount("NonExistent");

        assertEquals(1, testAccounts.size());
    }

    @Test
    void testDeleteAllAccounts() {
        testAccounts.addAccount(CHECKING);
        testAccounts.addAccount(SAVINGS);
        testAccounts.deleteAccount(CHECKING);
        testAccounts.deleteAccount(SAVINGS);

        assertEquals(0, testAccounts.size());

    }

    @Test
    void testAtValidIndex() {
        testAccounts.addAccount(CHECKING);
        testAccounts.addAccount(SAVINGS);

        assertEquals(CHECKING, testAccounts.at(0).getName());
        assertEquals(SAVINGS, testAccounts.at(1).getName());

    }

    @Test
    void testAtInvalidIndex() {
        testAccounts.addAccount(CHECKING);

        assertNull(testAccounts.at(-1));
        assertNull(testAccounts.at(1));
    }

    @Test
    void testFindByName_Found() {
        testAccounts.addAccount(CHECKING);
        testAccounts.addAccount(SAVINGS);

        Account found = testAccounts.findByName(CHECKING);
        assertNotNull(found);
        assertEquals(CHECKING, found.getName());
    }

    @Test
    void testFindByName_CaseSensitivity() {
        testAccounts.addAccount(CREDIT);

        Account found = testAccounts.findByName("credit card");
        assertNotNull(found);
        assertEquals(CREDIT, found.getName());
    }

    @Test
    void testFindByName_NotFound() {
        testAccounts.addAccount(CHECKING);

        Account found = testAccounts.findByName("NonExistent");
        assertNull(found);
    }
}


