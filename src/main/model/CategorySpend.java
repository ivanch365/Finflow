package model;

public class CategorySpend {
    private Category category;
    private double total;

    public CategorySpend(Category category, double total) {
        this.category = category;
        this.total = total;
    }

    public Category getCategory() {
        return category;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return String.format("%s: $%.2f", category.getName(), total);
    }
}
