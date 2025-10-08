package model;

import java.util.ArrayList;

public class Categories {
    private ArrayList<Category> categories;

    public Categories() {
        this.categories = new ArrayList<>();
    }

    public void addCategory(String name) {
        Category newCategory = new Category(name);
        if (!categories.contains(newCategory)) {
            categories.add(newCategory);
        }
    }

    public void deleteCategory(String name) {
        Category toDelete = new Category(name);
        categories.remove(toDelete);
    }

    public int size() {
        return categories.size();
    }

    public Category at(int n) {
        if (n >= 0 && n < categories.size()) {
            return categories.get(n);
        }
        return null;
    }

    public Category findByName(String name) {
        for (Category c : categories) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;

            }
        }
        return null;
    }

    public ArrayList<Category> getAll() {
        return categories;
    }
    
}
