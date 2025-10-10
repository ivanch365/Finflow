package model;

import java.util.ArrayList;

public class Accounts {
    private ArrayList<Account> accounts;

    // EFFECTS: constructs an accounts with empty list of accounts objects
    public Accounts() {
        this.accounts = new ArrayList<>();
    }

    // REQUIRES: name is not null
    // MODIFIES: this (accounts list)
    // EFFECTS: creates a new account with the given name and adds it to the list only if account 
    //          with the same name does not already exist
    public void addAccount(String name) {
        Account newAccount = new Account(name);
        if (!accounts.contains(newAccount)) {
            accounts.add(newAccount);
        }
    }

    // REQUIRES: name is not null
    // MODIFIES: this (accounts list)
    // EFFECTS: removes account matching the given name from the list, if it exists.
    public void deleteAccount(String name) {
        Account toDelete = new Account(name);
        accounts.remove(toDelete);
    }

    // EFFECTS: returns number of accounts
    public int size() {
        return accounts.size();
    }

    // REQUIRES: 0 <= n < size()
    // EFFECTS: returns account at a specified index n, or null if the index is out of bounds
    public Account at(int n) {
        if (n >= 0 && n < accounts.size()) {
            return accounts.get(n);
        }
        return null;
    }

    // REQUIRES: name is not null
    // EFFECTS: Searches the list and returns the first account whose name matches the given name,
    //          ignoring the uppercase or lowercase case. Returns null if no match is found.

    public Account findByName(String name) {
        for (Account a : accounts) {
            if (a.getName().equalsIgnoreCase(name)) {
                return a;
            }
        }
        return null;
    }

    // EFFECTS: returns internal list of all account objects
    public ArrayList<Account> getAll() {
        return accounts;
    }
}
