package model;

import java.util.ArrayList;

public class ReportByMonth {
    private ArrayList<MonthSpend> monthSpends;

    public ReportByMonth() {
        this.monthSpends = new ArrayList<>();
    }

    public void generateReport(Account account) {
        monthSpends.clear();

        for (Transaction t : account.getTransactions()) {
            String key = t.getYear() + "-" + t.getMonth();

            MonthSpend existing = null;
            for (MonthSpend ms : monthSpends) {
                if (ms.getMonth() == t.getMonth() && ms.getYear() == t.getYear()) {
                    existing = ms;
                    break;
                }
            }
            
            if (existing != null) {
                MonthSpend updated = new MonthSpend(existing.getMonth(), existing.getYear(), existing.getTotal() + t.getAmount());
                monthSpends.remove(existing);
                monthSpends.add(updated);
            } else {
                monthSpends.add(new MonthSpend(t.getMonth(), t.getYear(), t.getAmount()));
            }
        }
    }

    public ArrayList<MonthSpend> getMonthSpends() {
        return monthSpends;
    }
}
