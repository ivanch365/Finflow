package model;

import persistence.Writable;
import org.json.JSONObject;
import org.json.JSONArray;

import java.util.ArrayList;
import java.util.List;

// Represents the entire state of Finflow application, containing all accounts, payees, and categories
public class Finflow implements Writable {
    private List<Account> accounts;
    private List<Payee> payees;
    private List<Category> categories;

    // EFFECTS: constructs a new Finflow state with empty lists
    public Finflow() {
        this.accounts = new ArrayList<>();
        this.payees = new ArrayList<>();
        this.categories = new ArrayList<>();
        EventLog.getInstance().logEvent(new Event("Finflow application initialization/loaded."));

    }

    // REQUIRES: account is not null
    // MODIFIES: this
    // EFFECTS: adds an account to the list
    public void addAccount(Account account) {
        this.accounts.add(account);
    }

    // REQUIRES: payee is not null
    // MODIFIES: this
    // EFFECTS: adds a payee to the list
    public void addPayee(Payee payee) {
        this.payees.add(payee);
        EventLog.getInstance().logEvent(new Event("Payee added: " + payee.getName()));
    }

    // REQUIRES: category is not null
    // MODIFIES: this
    // EFFECTS: adds a category to the list
    public void addCategory(Category category) {
        this.categories.add(category);
        EventLog.getInstance().logEvent(new Event("Category added: " + category.getName()));
    }

    // EFFECTS: returns list of accounts
    public List<Account> getAccounts() {
        return accounts;
    }

    // EFFECTS: returns list of payees
    public List<Payee> getPayees() {
        return payees;
    }

    // EFFECTS: returns list of categories
    public List<Category> getCategories() {
        return categories;
    }

    @Override
    // EFFECTS: returns this as JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("accounts", accountsToJson());
        json.put("payees", payeesToJson());
        json.put("categories", categoriesToJson());
        return json;
    }

    // EFFECTS: returns accounts in this FinFlow as a JSON array
    private JSONArray accountsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Account a : accounts) {
            jsonArray.put(a.toJson());
        }
        return jsonArray;
    }

    // EFFECTS: returns payees in this FinFlow as a JSON array
    private JSONArray payeesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Payee p : payees) {
            jsonArray.put(p.toJson());
        }
        return jsonArray;
    }

    // EFFECTS: returns categories in this FinFlow as a JSON array
    private JSONArray categoriesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Category c : categories) {
            jsonArray.put(c.toJson());
        }
        return jsonArray;
    }



}
