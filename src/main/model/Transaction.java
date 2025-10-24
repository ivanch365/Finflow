package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.json.JSONObject;
import persistence.Writable;


public class Transaction implements Writable {
    private LocalDate date;
    private double amount;
    private Payee payee;
    private Category category;
    private String comment;

    // REQUIRES: date, payee, and category are not null
    // EFFECTS: constructs a transaction object with all details
    public Transaction(LocalDate date, double amount, Payee payee, Category category, String comment) {
        this.date = date;
        this.amount = amount;
        this.payee = payee;
        this.category = category;
        this.comment = comment;
    }

    // EFFECTS: returns date of transaction
    public LocalDate getDate() {
        return date;
    }

    // EFFECTS: returns amount of transaction (positive for deposit, negative for expense)
    public double getAmount() {
        return amount;
    }

    // EFFECTS: returns payee object for the transaction
    public Payee getPayee() {
        return payee;
    }

    // EFFECTS: returns category object for the transaction
    public Category getCategory() {
        return category;
    }

    // EFFECTS: returns comment object for the transaction
    public String getComment() {
        return comment;
    }

    // EFFECTS: returns month value (1-12) of the transaction date
    public int getMonth() {
        return date.getMonthValue();
    }

    // EFFECTS: returns year value of the transaction date
    public int getYear() {
        return date.getYear();
    }

    @Override
    // EFFECTS: returns detailed string representation of transaction, formatting date as 
    // yyyy-MM-dd and amount to two decimal places (example, "2025-09-09 | $-26.00 | Walmart | Groceries | Shopping")
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return String.format("%s | $%.2f | %s | %s | %s",
        date.format(formatter), amount, payee, category, comment);
    }

    @Override
    // EFFECTS: returns this as JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("date", date.toString());
        json.put("amount", amount);

        json.put("payeeName", payee.getName());
        json.put("categoryName", category.getName());
        json.put("comment", comment);
        return json;

    }

}
