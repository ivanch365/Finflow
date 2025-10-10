package model;

import java.util.ArrayList;

public class Accounts {
    private ArrayList<Account> accounts;

    // EFFECTS: constructs an accounts with empty list of accounts objects
    public Accounts() {
        this.accounts = new ArrayList<>();
    }

    // REQUIRES: name is not null and is non-empty
    // MODIFIES: this (accounts list)
    // EFFECTS: if account with the given name (regardless of lowercase or any other case) does not 
    //          already exist, a new account object with given name is created and added to the account list.
    //          otherwise, if duplicate is found, accounts list remains the same.
    public void addAccount(String name) {
        if (findByName(name) == null) {
            this.accounts.add(new Account(name));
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
