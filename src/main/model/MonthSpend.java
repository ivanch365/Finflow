package model;

public class MonthSpend {
    private int month;
    private int year;
    private double total;

    // REQUIRES: 1 <= month <= 12
    // EFFECTS: constructs a monthspend object with the given month, year, and
    // initial total amount
    public MonthSpend(int month, int year, double total) {
        this.month = month;
        this.year = year;
        this.total = total;
    }

    // EFFECTS: returns month value (1-12)
    public int getMonth() {
        return month;
    }

    // EFFECTS: returns year value
    public int getYear() {
        return year;
    }

    // EFFECTS: returns current accumulated total amount for the month/year
    public double getTotal() {
        return total;
    }

    // MODIFIES: this (total)
    // EFFECTS: adds the given amount to total for the month/year
    public void addToTotal(double amount) {
        this.total = this.total + amount;
    }

    @Override
    // EFFECTS: returns a formatted string representation showing full month name,
    // year, and the total amount
    // rounded to two decimal places (example, "September 2025: $3200.50")
    public String toString() {
        String[] monthNames = { "", "January", "February", "March", "April",
                "May", "June", "July", "August", "September", "October", "November", "December" };
        return String.format("%s %d: $%.2f", monthNames[month], year, total);

    }

}
