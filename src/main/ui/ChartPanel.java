package ui;

import model.CategorySpend;
import model.Account;
import model.Transaction;
import model.Category;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// panel responsible for displaying pie chart visual
// represents spending proportions by category for account

public class ChartPanel extends JPanel {
    private FinflowGUI gui;
    private int PIE_DIAMETER = 300;
    private List<Color> COLORS = List.of(Color.BLUE, Color.RED, Color.GREEN, Color.ORANGE,
    Color.MAGENTA, Color.CYAN, Color.PINK);

    // EFFECTS: constructs ChartPanel and links it to main GUI
    public ChartPanel(FinflowGUI gui) {
        this.gui = gui;
        setPreferredSize(new Dimension(500, 500));
        setBackground(Color.WHITE);

        Font defaultFont = getFont();
        Font boldFont = defaultFont.deriveFont(Font.BOLD, defaultFont.getSize());

        TitledBorder titledBorder = new TitledBorder("Spending distribution by Category (Pie Chart)");
        titledBorder.setTitleFont(boldFont);
        setBorder(titledBorder);
    }

    // REQUIRES: g is not null
    // MODIFIES: g
    // EFFECTS: paints component, drawing pie chart if transactions exist
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Account currentAccount = gui.getCurrentAccount();

        if (currentAccount == null || currentAccount.getTransactions().isEmpty()) {
            drawMessage(g, "Select account with transactions to view chart.");
            return;
        }

        List<CategorySpend> reportData = generateSpendingReport(currentAccount.getTransactions());
        if (reportData.isEmpty()) {
            drawMessage(g, "No spending transactions found for chart.");
            return;
        }
            drawPieChart(g, reportData);
            drawLegend(g, reportData);
    }

        // EFFECTS: aggregates transaction amounts by category
        //          only considers expenses (negative amounts)
        //          returns a list of CategorySpend objects with positive total amounts
        private List<CategorySpend> generateSpendingReport(List<Transaction> transactions) {
            Map<Category, Double> categoryTotals = new HashMap<>();
            double totalSpending = 0;

            for (Transaction t : transactions) {
                if (t.getAmount() < 0) {
                    Category cat = t.getCategory();
                    double expense = -t.getAmount();
                    categoryTotals.put(cat, categoryTotals.getOrDefault(cat, 0.0) + expense);
                    totalSpending += expense;
                }
            }

            if (totalSpending <= 0) {
                return new ArrayList<>();
            }

            List<CategorySpend> report = new ArrayList<>();
            for (Map.Entry<Category, Double> entry : categoryTotals.entrySet()) {
                if (entry.getValue() > 0) {
                    report.add(new CategorySpend(entry.getKey(), entry.getValue()));
                }
            }
            return report;
    }

    // MODIFIES: g
    // EFFECTS: draws centered pie chart based on the report data
    private void drawPieChart(Graphics g, List<CategorySpend> reportData) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int x = (getWidth() - PIE_DIAMETER) / 2;
        int y = (getHeight() - PIE_DIAMETER) / 2;
        int startAngle = 0;
        double totalSpending = reportData.stream().mapToDouble(CategorySpend::getTotal).sum();

        for (int i = 0; i < reportData.size(); i++) {
            CategorySpend cs = reportData.get(i);
            double percentage = cs.getTotal() / totalSpending;
            int arcAngle = (int) Math.round(percentage * 360);

            Color color = COLORS.get(i % COLORS.size());
            g2d.setColor(color);
            g2d.fillArc(x, y, PIE_DIAMETER, PIE_DIAMETER, startAngle, arcAngle);

            startAngle += arcAngle;
        }
    }

    // MODIFIES: g
    // EFFECTS: draws a legend next to chart showing color, category name, and percentage
    private void drawLegend(Graphics g, List<CategorySpend> reportData) {
        int xStart = (getWidth() / 2) + PIE_DIAMETER / 2 + 20;
        int yStart = 50;
        int lineHeight = 20;
        double totalSpending = reportData.stream().mapToDouble(CategorySpend::getTotal).sum();

        Graphics2D g2d = (Graphics2D) g;
        Font originalFont = g2d.getFont();
        Font boldFont = originalFont.deriveFont(Font.BOLD);
        g2d.setFont(boldFont);

        g.setColor(Color.BLACK);
        g.drawString("Category Legend:", xStart, yStart);

        for (int i = 0; i < reportData.size(); i++) {
            CategorySpend cs = reportData.get(i);
            Color color = COLORS.get(i % COLORS.size());
            double percentage = (cs.getTotal() / totalSpending) * 100;

            g.setColor(color);
            g.fillRect(xStart, yStart + lineHeight * (i + 1) - 10, 10, 10);
            g.setColor(Color.BLACK);
            g.drawString(String.format("%s (%.1f%%)", cs.getCategory().getName(), percentage), xStart + 15, yStart + lineHeight * (i +1));
        }
    }

    // MODIFIES: g
    // EFFECTS: draws centered text message when no chart can be displayed
    private void drawMessage(Graphics g, String message) {
        g.setColor(Color.GRAY);
        FontMetrics fm = g.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(message)) / 2;
        int y = getHeight() / 2;
        g.drawString(message, x, y);
    }

}
