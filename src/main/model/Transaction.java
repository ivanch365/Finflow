package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private LocalDate date;
    private double amount;
    private Payee payee;
    private Category category;
    private String comment;

    public Transaction(LocalDate date, double amount, Payee payee, Category category, String comment) {
        this.date = date;
        this.amount = amount;
        this.payee = payee;
        this.category = category;
        this.comment = comment;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }

    public Payee getPayee() {
        return payee;
    }

    public Category getCategory() {
        return category;
    }

    public String getComment() {
        return comment;
    }

    public int getMonth() {
        return date.getMonthValue();
    }

    public int getYear() {
        return date.getYear();
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return String.format("%s | $%.2f | %s | %s | %s",
        date.format(formatter), amount, payee, category, comment);
    }

}
