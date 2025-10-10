package model;

import java.util.ArrayList;

public class Payees {
    private ArrayList<Payee> payees;

    // EFFECTS: constructs payees with empty list of payee objects
    public Payees() {
        this.payees = new ArrayList<>();
    }

    // REQUIRES: name is not null
    // MODIFIES: this (payees list)
    // EFFECTS: creates a new payee and adds it tot the list only if payee with the same name
    //          does not already exist
    public void addPayee(String name) {
        Payee newPayee = new Payee(name);
        if (!payees.contains(newPayee)) {
            payees.add(newPayee);
        }
    }

    // REQUIRES: name is not null
    // MODIFIES: this (payees list)
    // EFFECTS: removes payee matching the given name from the list, if it exists
    public void deletePayee(String name) {
        Payee toDelete = new Payee(name);
        payees.remove(toDelete);
    }

    // EFFECTS: returns the number of payees
    public int size() {
        return payees.size();
    }

    // REQUIRES: 0 <= n < size()
    // EFFECTS: returns payee at specified index n, or null if the index is out of bounds
    public Payee at(int n) {
        if (n >= 0 && n < payees.size()) {
            return payees.get(n);
        }
        return null;
    }

    // REQUIRES: name is not null
    // EFFECTS: searches the list and returns the first payee whose name matches the given name,
    //          does not take into account the lowercase/uppercase cases. Returns null if no match was found.
    public Payee findByName(String name) {
        for (Payee p : payees) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    // EFFECTS: Returns the internal list of all Payee objects
    public ArrayList<Payee> getAll() {
        return payees;
    }

}
