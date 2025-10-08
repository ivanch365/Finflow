package model;

import java.util.ArrayList;

public class Accounts {
    private ArrayList<Account> accounts;

    public Accounts() {
        this.accounts = new ArrayList<>();
    }

    public void addAccount(String name) {
        Account newAccount = new Account(name);
        if (!accounts.contains(newAccount)) {
            accounts.add(newAccount);
        }
    }

    public void deleteAccount(String name) {
        Account toDelete = new Account(name);
        accounts.remove(toDelete);
    }

    public int size() {
        return accounts.size();
    }

    public Account at(int n) {
        if (n >= 0 && n < accounts.size()) {
            return accounts.get(n);
        }
        return null;
    }

    public Account findByName(String name) {
        for (Account a : accounts) {
            if (a.getName().equalsIgnoreCase(name)) {
                return a;
            }
        }
        return null;
    }

    public ArrayList<Account> getAll() {
        return accounts;
    }
}
