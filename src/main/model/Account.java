package model;

import java.util.ArrayList;

import org.json.JSONObject;
import org.json.JSONArray;
import persistence.Writable;

public class Account implements Writable {
    private String name;
    private ArrayList<Transaction> transactions;

    // EFFECTS: Constructs and account with a given name and initializes an empty
    // list of transactions
    public Account(String name) {
        this.name = name;
        this.transactions = new ArrayList<>();
        EventLog.getInstance().logEvent(new Event("Created Account: " + name));
    }

    // EFFECTS: Return the name of this account
    public String getName() {
        return name;
    }

    // REQUIRES: transaction is not null
    // MODIFIES: this (transaction list)
    // EFFECTS: if the transaction amount (added to the current balance) does not
    // result in a negative balance,
    // the transaction is added to the list, and returns true. Otherwise, the
    // transaction is rejected,
    // and returns false.
    public boolean addTransaction(Transaction transaction) {
        double newBalance = this.balance() + transaction.getAmount();

        if (newBalance >= 0.0) {
            transactions.add(transaction);
            String type = (transaction.getAmount() < 0) ? "Expense" : "Deposit";
            EventLog.getInstance().logEvent(new Event(type + " added to Account: "
                    + name + " - Comment: " + transaction.getComment()));

            return true;
        } else {
            EventLog.getInstance().logEvent(new Event("Transaction to Account: "
                    + name + " rejected: Insufficient funds."));
            return false;
        }
    }

    // REQUIRES: transaction is not null
    // MODIFIES: this (transactions list)
    // EFFECTS: Removes the first instance of the specified transaction from the
    // list, it it exists.
    // Removes using the transaction class's equals() method.
    public void deleteTransaction(Transaction transaction) {
        boolean removed = transactions.remove(transaction);
        if (removed) {
            EventLog.getInstance().logEvent(new Event("Transaction removed from Account: "
                    + name + " - Comment: " + transaction.getComment()));
        }
    }

    // EFFECTS: calculates and returns the total sum of the amounts of all
    // transactions in this account
    public double balance() {
        double total = 0;
        for (Transaction t : transactions) {
            total = total + t.getAmount();
        }
        return total;
    }

    // EFFECTS: returns the list of all transactions in this account
    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    @Override
    // EFFECTS: returns account's name, giving a string representation of the
    // object. Used for printing account directly.
    public String toString() {
        return name;
    }

    @Override
    // EFFECTS: returns true if this account is logically equal to the given object,
    // and false otherwise.
    // Accounts are equal if they are of the same class and have the same name.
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

    @Override
    // EFFECTS: returns this as JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("transactions", transactionsToJson());
        return json;
    }

    // EFFECTS: returns transactions in this Account as a JSON array
    private JSONArray transactionsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Transaction t : transactions) {
            jsonArray.put(t.toJson());
        }
        return jsonArray;
    }

}
