package model;

import org.json.JSONObject;
import persistence.Writable;

public class Payee implements Writable {
    private String name;

    // EFFECTS: constructs payee with given name
    public Payee(String name) {
        this.name = name;
    }

    // EFFECTS: returns name of the payee
    public String getName() {
        return name;
    }

    // MODIFIES: this (name)
    // EFFECTS: sets name of this payee to the new name
    public void setName(String name) {
        this.name = name;
    }

    @Override
    // EFFECTS: returns payee's name, giving string representation
    public String toString() {
        return name;
    }

    @Override
    // EFFECTS: returns true if payee is logically equal to the given object, and false otherwise.
    //          Two payees are equal if they are of the same class and have the same name.
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Payee payee = (Payee) obj;
        return name.equals(payee.name);
    }

    @Override
    // EFFECTS: returns this as JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        return json;
    }


}
