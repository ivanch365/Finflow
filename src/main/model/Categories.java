package model;

import java.util.ArrayList;

public class Categories {
    private ArrayList<Category> categories;

    // EFFECTS: Constructs categories with empty list of category objects
    public Categories() {
        this.categories = new ArrayList<>();
    }

    // REQUIRES: name is not null
    // MODIFIES: this (categories list)
    // EFFECTS: creates new category and adds it to the list 
    //          if a category with the same name does not already exist
    public void addCategory(String name) {
        Category newCategory = new Category(name);
        if (!categories.contains(newCategory)) {
            categories.add(newCategory);
        }
    }

    // REQUIRES: name is not null
    // MODIFIES: this (categories list)
    // EFFECTS: removes category matching the given name from the list, if it exists.
    public void deleteCategory(String name) {
        Category toDelete = new Category(name);
        categories.remove(toDelete);
    }

    // EFFECTS: returns number of categories 
    public int size() {
        return categories.size();
    }

    // REQUIRES: 0 <= n <= size()
    // EFFECTS: returns category at a specified index n, or null if the index is out of bounds
    public Category at(int n) {
        if (n >= 0 && n < categories.size()) {
            return categories.get(n);
        }
        return null;
    }

    // REQUIRES: name is not null
    // EFFECTS: searches the list and returns the first category whose name matches the given name,
    //          does not take into account lowercase/uppercase cases. Returns null if no match is found.
    public Category findByName(String name) {
        for (Category c : categories) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;

            }
        }
        return null;
    }

    // EFFECTS: returnss internal list of all category objects
    public ArrayList<Category> getAll() {
        return categories;
    }

}
