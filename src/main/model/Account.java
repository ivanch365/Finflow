package model;

import java.util.ArrayList;

public class Account {
    private String name;
    private ArrayList<Transaction> transactions;
    
    public Account(String name) {
        this.name = name;
        this.transactions = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void deleteTransaction(Transaction transaction) {
        transactions.remove(transaction);
    }

    public double balance() {
        double total = 0;
        for (Transaction t : transactions) {
            total = total + t.getAmount();
        }
        return total;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } 
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Account account = (Account) obj;
        return name.equals(account.name);
    }

}
