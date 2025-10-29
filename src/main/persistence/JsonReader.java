package persistence;

import model.Account;
import model.Category;
import model.Finflow;
import model.Payee;
import model.Transaction;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads Finflow data from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads Finflow from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Finflow read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseFinflow(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }
        return contentBuilder.toString();
    }

    // EFFECTS: parses Finflow from JSON object and returns it
    private Finflow parseFinflow(JSONObject jsonObject) {
        Finflow finflow = new Finflow();
        addCategories(finflow, jsonObject);
        addPayees(finflow, jsonObject);
        addAccounts(finflow, jsonObject);
        return finflow;

    }

    // MODIFIES: finflow
    // EFFECTS: parses categories from JSON object and adds them to finflow
    private void addCategories(Finflow finflow, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("categories");
        for (Object json : jsonArray) {
            JSONObject nextCategory = (JSONObject) json;
            String name = nextCategory.getString("name");
            finflow.addCategory(new Category(name));
        }
    }

    // MODIFIES: finflow
    // EFFECTS: parses payees from JSON object and adds them to finflow
    private void addPayees(Finflow finflow, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("payees");
        for (Object json : jsonArray) {
            JSONObject nextPayee = (JSONObject) json;
            String name = nextPayee.getString("name");
            finflow.addPayee(new Payee(name));
        }
    }

    // MODIFIES: finflow
    // EFFECTS: parses accounts from JSON object and adds them to finflow
    private void addAccounts(Finflow finflow, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("accounts");
        for (Object json : jsonArray) {
            JSONObject nextAccount = (JSONObject) json;
            addAccount(finflow, nextAccount);
        }
    }

    // MODIFIES: finflow
    // EFFECTS: parses account from JSON object and adds it to finflow
    private void addAccount(Finflow finflow, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Account account = new Account(name);
        addTransactions(finflow, account, jsonObject);
        finflow.addAccount(account);
    }

    // MODIFIES: finflow, account
    // EFFECTS: parses transactions from JSON object and adds them to account
    private void addTransactions(Finflow finflow, Account account, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("transactions");
        for (Object json : jsonArray) {
            JSONObject nextTransaction = (JSONObject) json;
            addTransaction(finflow, account, nextTransaction);
        }
    }

    // MODIFIES: finflow, account
    // EFFECTS: parses transaction from JSON object and adds it to account
    private void addTransaction(Finflow finflow, Account account, JSONObject jsonObject) {
        LocalDate date = LocalDate.parse(jsonObject.getString("date"));
        double amount = jsonObject.getDouble("amount");
        String comment = jsonObject.getString("comment");

        String payeeName = jsonObject.getString("payeeName");
        Payee payee = finflow.getPayees().stream().filter(p -> p.getName().equalsIgnoreCase(payeeName))
                .findFirst()
                .orElse(new Payee(payeeName));

        String categoryName = jsonObject.getString("categoryName");
        Category category = finflow.getCategories().stream().filter(c -> c.getName().equalsIgnoreCase(categoryName))
                .findFirst()
                .orElse(new Category(categoryName));

        Transaction transaction = new Transaction(date, amount, payee, category, comment);
        account.getTransactions().add(transaction);
    }

}
