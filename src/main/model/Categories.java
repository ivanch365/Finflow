package model;

import java.util.ArrayList;

public class Categories {
    private ArrayList<Category> categories;

    // EFFECTS: Constructs categories with empty list of category objects
    public Categories() {
        this.categories = new ArrayList<>();
    }

    // REQUIRES: name is not null and non-empty string
    // MODIFIES: this (categories list)
    // EFFECTS: if category with given anme does not already exist, a new category
    //          is created and added to the list. otherwise, the list remains the same.
    public void addCategory(String name) {
        if (findByName(name) == null) {
            this.categories.add(new Category(name));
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
    // EFFECTS: searches the list and returns the first category object whose name matches the given name,
    //          does not take into account lowercase/uppercase cases. Returns null if no match is found.
    public Category findByName(String name) {
        for (Category c : this.categories) {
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
