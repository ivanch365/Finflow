package model;

public class MonthSpend {
    private int month;
    private int year;
    private double total;

    public MonthSpend(int month, int year, double total) {
        this.month = month;
        this.year = year;
        this.total = total;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        String[] monthNames = {"", "January", "February", "March", "April", 
        "May", "June", "July", "August", "September", "October", "November", "December"};
        return String.format("%s %d: $%.2f", monthNames[month], year, total);

    }

}
