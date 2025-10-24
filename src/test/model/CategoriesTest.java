package model;

import model.Category;
import model.Categories;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class CategoriesTest {

    private Categories testCategories;

    private static final String FOOD = "Food";
    private static final String TRANSPORT = "Transport";
    private static final String INCOME = "Income";

    @BeforeEach
    void runBefore() {
        testCategories = new Categories();
    }

    @Test
    void testConstructor() {
        assertEquals(0, testCategories.size());
        assertTrue(testCategories.getAll().isEmpty());
    }

    @Test
    void testAddCategory() {
        testCategories.addCategory(FOOD);

        assertEquals(1, testCategories.size());
        assertEquals(FOOD, testCategories.at(0).getName());
    }

    @Test
    void testAt_IndexOutOfBounds() {
        testCategories.addCategory(FOOD);

        assertNull(testCategories.at(-1));

        assertNull(testCategories.at(1));

        assertNull(testCategories.at(99));

        Categories emptyCategories = new Categories();
        assertNull(emptyCategories.at(0));
    }

    @Test
    void testAddMultipleCategories() {
        testCategories.addCategory(FOOD);
        testCategories.addCategory(TRANSPORT);

        assertEquals(2, testCategories.size());
    }

    @Test
    void testAddDuplicateCategory_SameCase() {
        testCategories.addCategory(FOOD);
        testCategories.addCategory(FOOD);

        assertEquals(1, testCategories.size());
    }

    @Test
    void testAddDuplicateCategory_DifferentCase() {
        testCategories.addCategory(FOOD);
        testCategories.addCategory("food");

        assertEquals(1, testCategories.size());
    }

    @Test
    void testDeleteCategory() {
        testCategories.addCategory(FOOD);
        testCategories.addCategory(TRANSPORT);
        testCategories.deleteCategory(FOOD);

        assertEquals(1, testCategories.size());
        assertEquals(TRANSPORT, testCategories.at(0).getName());
    }

    @Test
    void testDeleteNonExistentCategory() {
        testCategories.addCategory(FOOD);
        testCategories.addCategory("NonExistent");

        assertEquals(2, testCategories.size());
    }

    @Test
    void testFindByName_Found() {
        testCategories.addCategory(FOOD);
        testCategories.addCategory(INCOME);

        Category found = testCategories.findByName(INCOME);
        assertNotNull(found);
        assertEquals(INCOME, found.getName());
    }

    @Test
    void testFindByName_NotFound() {
        testCategories.addCategory(FOOD);

        Category found = testCategories.findByName("Bills");
        assertNull(found);
    }

    
}
