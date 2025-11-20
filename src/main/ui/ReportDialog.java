package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

// dialog window for displaying text-based reports (Category or Monthly)
@ExcludeFromJacocoGeneratedReport
public class ReportDialog extends JDialog {
    private JTextArea reportArea;

    // EFFECTS: constructs dialog with title and sets report content
    public ReportDialog(JFrame parent, String title, String reportContent) {
        super(parent, title, true);
        setLayout(new BorderLayout());
        setSize(600, 400);

        reportArea = new JTextArea(reportContent);
        reportArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        reportArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(reportArea);
        add(scrollPane, BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(new CloseButtonListener());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(parent);
    }

    @ExcludeFromJacocoGeneratedReport
    private class CloseButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            dispose();
        }
    }
}
