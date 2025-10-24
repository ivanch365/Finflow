package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class CategorySpendTest {

    private Category testCategory;
    private CategorySpend testCategorySpend;
    private final double INITIAL_TOTAL = 50.00;

    @BeforeEach
    void runBefore() {
        testCategory = new Category("Entertainment");
        testCategorySpend = new CategorySpend(testCategory, INITIAL_TOTAL);

    }

    @Test
    void testConstructor() {
        assertEquals(testCategory, testCategorySpend.getCategory());
        assertEquals(INITIAL_TOTAL, testCategorySpend.getTotal());

    }

    @Test
    void testAddToTotal_PositiveAmount() {
        testCategorySpend.addToTotal(25.50);
        assertEquals(75.50, testCategorySpend.getTotal());

    }

    @Test
    void testAddToTotal_NegativeAmount() {
        testCategorySpend.addToTotal(-10.00);
        assertEquals(40.00, testCategorySpend.getTotal());

    }

    @Test
    void testAddToTotal_MultipleAmounts() {
        testCategorySpend.addToTotal(100.00);
        testCategorySpend.addToTotal(50.00);
        testCategorySpend.addToTotal(-20.00);
        assertEquals(180.00, testCategorySpend.getTotal());

    }

    @Test
    void testToString_Positive() {
        String expected = "Entertainment: $50.00";
        assertEquals(expected, testCategorySpend.toString());
    }

    @Test
    void testToString_Negative() {
        CategorySpend cs = new CategorySpend(new Category("Bills"), -25.00);
        String expected = "Bills: $-25.00";
        assertEquals(expected, cs.toString());
    }
}
