package model;

import model.Payee;
import model.Payees;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.util.ArrayList;

@ExcludeFromJacocoGeneratedReport
public class PayeesTest {
    
    private Payees testPayees;

    private static final String WALMART = "Walmart";
    private static final String TARGET = "Target";
    private static final String AMAZON = "Amazon";
    
    @BeforeEach
    void runBefore() {
        testPayees = new Payees();
    }

    @Test
    void testConstructor() {
        assertEquals(0, testPayees.size());
    }

    @Test
    void testGetAll() {
        testPayees.addPayee(WALMART);
        testPayees.addPayee(TARGET);

        ArrayList<Payee> allPayees = testPayees.getAll();

        assertNotNull(allPayees);
        assertEquals(2, allPayees.size());

        assertEquals(WALMART, allPayees.get(0).getName());
        assertEquals(TARGET, allPayees.get(1).getName());
    }

    @Test
    void testAddPayee() {
        testPayees.addPayee(WALMART);

        assertEquals(1, testPayees.size());
        assertEquals(WALMART, testPayees.at(0).getName());
    }

    @Test
    void testAddMultiplePayees() {
        testPayees.addPayee(WALMART);
        testPayees.addPayee(TARGET);
        testPayees.addPayee(AMAZON);

        assertEquals(3, testPayees.size());
        assertEquals(WALMART, testPayees.at(0).getName());
        assertEquals(TARGET, testPayees.at(1).getName());
        assertEquals(AMAZON, testPayees.at(2).getName());
    }

    @Test
    void testAddDuplicatePayee() {
        testPayees.addPayee(WALMART);
        testPayees.addPayee(WALMART);

        assertEquals(1, testPayees.size());
    }

    @Test
    void testEmptyPayeeName() {
        String emptyName = "";
        testPayees.addPayee(emptyName);

        assertEquals(1, testPayees.size());
        assertEquals(emptyName, testPayees.at(0).getName());
    }

    @Test
    void testDeletePayee() {
        testPayees.addPayee(WALMART);
        testPayees.addPayee(TARGET);
        testPayees.deletePayee(WALMART);

        assertEquals(1, testPayees.size());
        assertEquals(TARGET, testPayees.at(0).getName());
    }

    @Test
    void testDeleteNonExistentPayee() {
        testPayees.addPayee(WALMART);
        testPayees.deletePayee("NonExistent");

        assertEquals(1, testPayees.size());
    }

    @Test
    void testDeleteAllPayees() {
        testPayees.addPayee(WALMART);
        testPayees.addPayee(TARGET);
        testPayees.deletePayee(WALMART);
        testPayees.deletePayee(TARGET);

        assertEquals(0, testPayees.size());

    }

    @Test
    void testSize() {
        assertEquals(0, testPayees.size());

        testPayees.addPayee("Store 1");
        assertEquals(1, testPayees.size());

        testPayees.addPayee("Store 2");
        assertEquals(2, testPayees.size());
        
        testPayees.addPayee("Store 3");
        assertEquals(3, testPayees.size());
        
    }

    @Test
    void testAt() {
        String first = "First";
        String second = "Second";
        String third = "Third";

        testPayees.addPayee(first);
        testPayees.addPayee(second);
        testPayees.addPayee(third);

        assertEquals(first, testPayees.at(0).getName());
        assertEquals(second, testPayees.at(1).getName());
        assertEquals(third, testPayees.at(2).getName());

    }

    @Test
    void testAtInvalidIndex() {
        testPayees.addPayee("Store");

        assertNull(testPayees.at(-1));
        assertNull(testPayees.at(10));
    }

    @Test
    void testFindByName() {
        testPayees.addPayee(WALMART);
        testPayees.addPayee(TARGET);

        Payee found = testPayees.findByName(WALMART);
        assertNotNull(found);
        assertEquals(WALMART, found.getName());

    }

    @Test
    void testFindNameCaseInsensitive() {
        String originalName = "wAlMart";
        String searchName = "Walmart";

        testPayees.addPayee(originalName);

        Payee found = testPayees.findByName(searchName);
        assertNotNull(found);
        assertEquals(originalName, found.getName());

    }

    @Test
    void testFindByNameNotFound() {
        testPayees.addPayee(WALMART);

        Payee found = testPayees.findByName("NonExistent");
        assertNull(found);
    }


}
