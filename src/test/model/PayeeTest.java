package model;

import model.Payee;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class PayeeTest {

    private Payee testPayee;
    private static final String INITIAL_NAME = "Walmart";
    private static final String NEW_NAME = "New Name";

    @BeforeEach
    void runBefore() {
        testPayee = new Payee(INITIAL_NAME);
    }

    @Test
    void testConstructor() {
        assertEquals(INITIAL_NAME, testPayee.getName());

    }

    @Test
    void testGetName() {
        assertEquals(INITIAL_NAME, testPayee.getName());
    }

    @Test
    void testSetName() {
        testPayee.setName(NEW_NAME);
        assertEquals(NEW_NAME, testPayee.getName());

    }

    @Test
    void testEmptyName() {
        Payee payee = new Payee("");
        assertEquals("", payee.getName());

        payee.setName("");
        assertEquals("", payee.getName());
    }

    @Test
    void testToString() {
        assertEquals(INITIAL_NAME, testPayee.toString());

    }

    @Test
    void testEqualsSameName() {
        Payee payee2 = new Payee("Walmart");
        assertTrue(testPayee.equals(payee2));
    }

    @Test
    void testEqualsDifferentName() {
        Payee payee3 = new Payee("Different Store");
        assertFalse(testPayee.equals(payee3));
    }

    @Test
    void testEqualsSelf() {
        assertTrue(testPayee.equals(testPayee));
    }

    @Test
    void testEqualsNull() {
        assertFalse(testPayee.equals(null));
    }

    @Test
    void testEqualsDifferentClass() {
        assertFalse(testPayee.equals("Store"));
    }

}
