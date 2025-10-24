package model;

import model.Category;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class CategoryTest {

    private Category testCategory;
    private static final String INITIAL_NAME = "Groceries";
    private static final String NEW_NAME = "New Category";

    @BeforeEach
    void runBefore() {
        testCategory = new Category(INITIAL_NAME);
    }

    @Test
    void testConstructor() {
        assertEquals(INITIAL_NAME, testCategory.getName());
    }

    @Test
    void testGetName() {
        assertEquals(INITIAL_NAME, testCategory.getName());
    }

    @Test
    void testSetName() {
        testCategory.setName(NEW_NAME);
        assertEquals(NEW_NAME, testCategory.getName());
    }

    @Test
    void testEmptyName() {
        Category category = new Category("");
        assertEquals("", category.getName());

        category.setName("");
        assertEquals("", category.getName());
    }

    @Test
    void testSpecialCharacters() {
        Category category = new Category("Restaurant & Cafe");
        assertEquals("Restaurant & Cafe", category.getName());
    }

    @Test
    void testToString() {
        assertEquals(INITIAL_NAME, testCategory.toString());
    }

    @Test
    void testEqualsSameName() {
        Category cat2 = new Category(INITIAL_NAME);
        assertTrue(testCategory.equals(cat2));

    }

    @Test
    void testEqualsDifferentName() {
        Category cat3 = new Category("Utilities");
        assertFalse(testCategory.equals(cat3));

    }

    @Test
    void testEqualsSelf() {
        assertTrue(testCategory.equals(testCategory));
    }

    @Test
    void testEqualsNull() {
        assertFalse(testCategory.equals(null));
    }

    @Test
    void testEqualsDifferentClass() {
        assertFalse(testCategory.equals("Food"));
    }


}
