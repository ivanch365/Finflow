package model;

public class CategorySpend {
    private Category category;
    private double total;

    // EFFECTS: constructs categoryspend object linking category to an initial total amount
    public CategorySpend(Category category, double total) {
        this.category = category;
        this.total = total;
    }

    // EFFECTS: returns category object associated with the spending entry
    public Category getCategory() {
        return category;
    }

    // EFFECTS: returns current accumulated total amount for the category
    public double getTotal() {
        return total;
    }

    // MODIFIES: this (total)
    // EFFECTS: adds the given amount to the total for the category
    public void addToTotal(double amount) {
        this.total = this.total + amount;
    }

    @Override
    // EFFECTS: returns formatted string representation showing category name and total amount
    //          rounded to 2 decimal places (example, "Tuition: $200.00")
    public String toString() {
        return String.format("%s: $%.2f", category.getName(), total);
    }
}
