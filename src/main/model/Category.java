package model;

import org.json.JSONObject;
import persistence.Writable;

public class Category implements Writable {
    private String name;

    // EFFECTS: constructs a category with the given name
    public Category(String name) {
        this.name = name;
    }

    // EFFECTS: returns the name of this category
    public String getName() {
        return name;
    }

    // MODIFIES: this (name)
    // EFFECTS: sets name of this category to the new name
    public void setName(String name) {
        this.name = name;
    }

    @Override
    // EFFECTS: Returns category's name, giving string representation
    public String toString() {
        return name;
    }

    @Override
    // EFFECTS: returns true if this category is logically equal to the given object, and false otherwise.
    //          Two categories are equal if they are of same class and have same name
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Category category = (Category) obj;
        return name.equals(category.name);
    }

    @Override
    // EFFECTS: returns this as JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        return json;
    }
}
