package model;

import java.util.ArrayList;

public class Payees {
    private ArrayList<Payee> payees;

    public Payees() {
        this.payees = new ArrayList<>();
    }

    public void addPayee(String name) {
        Payee newPayee = new Payee(name);
        if (!payees.contains(newPayee)) {
            payees.add(newPayee);
        }
    }

    public void deletePayee(String name) {
        Payee toDelete = new Payee(name);
        payees.remove(toDelete);
    }

    public int size() {
        return payees.size();
    }

    public Payee at(int n) {
        if (n >= 0 && n < payees.size()) {
            return payees.get(n);
        }
        return null;
    }

    public Payee findByName(String name) {
        for (Payee p : payees) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<Payee> getAll() {
        return payees;
    }

}
