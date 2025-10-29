package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class MonthSpendTest {

    private MonthSpend testMonthSpend;
    private final int month = 10;
    private final int year = 2025;
    private final double initial = 1500.00;

    @BeforeEach
    void runBefore() {
        testMonthSpend = new MonthSpend(month, year, initial);
    }

    @Test
    void testConstructor() {
        assertEquals(month, testMonthSpend.getMonth());
        assertEquals(year, testMonthSpend.getYear());
        assertEquals(initial, testMonthSpend.getTotal());
    }

    @Test
    void testAddToTotal() {
        testMonthSpend.addToTotal(250.75);
        assertEquals(1750.75, testMonthSpend.getTotal());
    }

    @Test
    void testAddToTotalNegative() {
        testMonthSpend.addToTotal(-50.00);
        assertEquals(1450.00, testMonthSpend.getTotal());
    }

    @Test
    void testToString() {
        String expected = "October 2025: $1500.00";
        assertEquals(expected, testMonthSpend.toString());
    }

    @Test
    void testToStringDifferentMonth() {
        MonthSpend ms = new MonthSpend(1, 2024, 100.00);
        String expected = "January 2024: $100.00";
        assertEquals(expected, ms.toString());
    }

    @Test
    void testToStringDifferentYear() {
        MonthSpend ms = new MonthSpend(5, 1991, 1300.20);
        String expected = "May 1991: $1300.20";
        assertEquals(expected, ms.toString());

        
    }
}
