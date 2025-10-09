package model;

import java.util.ArrayList;

public class ReportByCategory {
    private ArrayList<CategorySpend> categorySpends;

    public ReportByCategory() {
        this.categorySpends = new ArrayList<>();
    }

    public void generateReport(Account account, int month, int year) {
        categorySpends.clear();

        for (Transaction t : account.getTransactions()) {
            if (t.getMonth() == month && t.getYear() == year) {
                Category cat = t.getCategory();

                CategorySpend existing = null;
                for (CategorySpend cs : categorySpends) {
                    if (cs.getCategory().equals(cat)) {
                        existing = cs;
                        break;
                    }
                }

                if (existing != null) {
                    CategorySpend updated = new CategorySpend(existing.getCategory(), existing.getTotal() + t.getAmount());
                    categorySpends.remove(existing);
                    categorySpends.add(updated);
                } else {
                    categorySpends.add(new CategorySpend(cat, t.getAmount()));
                }
            }
        }
    }

    public ArrayList<CategorySpend> getCategorySpends() {
        return categorySpends;
    }
    


}
