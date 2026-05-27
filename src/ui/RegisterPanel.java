package ui;

import service.AdmissionService;
import javax.swing.*;
import java.awt.*;

public class RegisterPanel extends JPanel {

    private AdmissionService service;

    private JTextField nameField, emailField, phoneField, courseField, ageField, pctField;
    private JComboBox<String> genderBox;
    private JLabel resultLabel;

    public RegisterPanel(AdmissionService service) {
        this.service = service;
        setBackground(new Color(240, 244, 252));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // ── Title ─────────────────────────────────────────────────────────────
        JLabel title = new JLabel("Register New Student");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(25, 55, 109));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        // ── Form card ─────────────────────────────────────────────────────────
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 235), 1, true),
                BorderFactory.createEmptyBorder(28, 32, 28, 32)));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(8, 8, 8, 8);
        gc.fill   = GridBagConstraints.HORIZONTAL;

        nameField   = styledField(20);
        emailField  = styledField(20);
        phoneField  = styledField(20);
        courseField = styledField(20);
        ageField    = styledField(6);
        pctField    = styledField(6);
        genderBox   = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        styleCombo(genderBox);

        // Row 0
        addRow(card, gc, 0, "Full Name *",   nameField,   "Course *", courseField);
        // Row 1
        addRow(card, gc, 1, "Email *",       emailField,  "Phone *",  phoneField);
        // Row 2 – narrower fields + gender
        gc.gridx = 0; gc.gridy = 2; gc.weightx = 0;
        card.add(label("Age *"), gc);
        gc.gridx = 1; gc.weightx = 0.3;
        card.add(ageField, gc);
        gc.gridx = 2; gc.weightx = 0;
        card.add(label("Gender *"), gc);
        gc.gridx = 3; gc.weightx = 0.3;
        card.add(genderBox, gc);

        // Row 3
        gc.gridx = 0; gc.gridy = 3; gc.weightx = 0;
        card.add(label("12th % *"), gc);
        gc.gridx = 1; gc.weightx = 0.3;
        card.add(pctField, gc);

        // Row 4 – Register button
        JButton registerBtn = primaryButton("  Register Student  ");
        registerBtn.addActionListener(e -> handleRegister());
        gc.gridx = 0; gc.gridy = 4; gc.gridwidth = 4; gc.weightx = 0;
        gc.fill = GridBagConstraints.NONE;
        gc.anchor = GridBagConstraints.WEST;
        gc.insets = new Insets(18, 8, 8, 8);
        card.add(registerBtn, gc);

        // Row 5 – result label
        resultLabel = new JLabel(" ");
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        gc.gridy = 5; gc.gridwidth = 4; gc.fill = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(4, 8, 4, 8);
        card.add(resultLabel, gc);

        // Reset button
        JButton resetBtn = secondaryButton("Clear");
        resetBtn.addActionListener(e -> clearForm());
        gc.gridy = 6; gc.gridwidth = 1; gc.fill = GridBagConstraints.NONE;
        gc.insets = new Insets(2, 8, 8, 8);
        card.add(resetBtn, gc);

        JScrollPane scroll = new JScrollPane(card);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(new Color(240, 244, 252));
        add(scroll, BorderLayout.CENTER);
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private void addRow(JPanel p, GridBagConstraints gc,
                        int row, String l1, JComponent f1,
                        String l2, JComponent f2) {
        gc.gridy = row;
        gc.gridx = 0; gc.weightx = 0;   p.add(label(l1), gc);
        gc.gridx = 1; gc.weightx = 0.5; p.add(f1, gc);
        gc.gridx = 2; gc.weightx = 0;   p.add(label(l2), gc);
        gc.gridx = 3; gc.weightx = 0.5; p.add(f2, gc);
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        l.setForeground(new Color(60, 70, 90));
        return l;
    }

    private JTextField styledField(int cols) {
        JTextField f = new JTextField(cols);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 230)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        return f;
    }

    private void styleCombo(JComboBox<?> c) {
        c.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        c.setBackground(Color.WHITE);
    }

    private JButton primaryButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setBackground(new Color(25, 55, 109));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
        return b;
    }

    private JButton secondaryButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        b.setBackground(new Color(230, 235, 245));
        b.setForeground(new Color(60, 70, 90));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(7, 16, 7, 16));
        return b;
    }

    // ── Logic ─────────────────────────────────────────────────────────────────

    private void handleRegister() {
        try {
            String name   = nameField.getText().trim();
            String email  = emailField.getText().trim();
            String phone  = phoneField.getText().trim();
            String course = courseField.getText().trim();
            int    age    = Integer.parseInt(ageField.getText().trim());
            String gender = (String) genderBox.getSelectedItem();
            double pct    = Double.parseDouble(pctField.getText().trim());

            String result = service.registerStudent(name, email, phone, course, age, gender, pct);

            if (result.startsWith("SUCCESS")) {
                resultLabel.setForeground(new Color(39, 174, 96));
                clearForm();
            } else {
                resultLabel.setForeground(new Color(192, 57, 43));
            }
            resultLabel.setText(result);

        } catch (NumberFormatException ex) {
            resultLabel.setForeground(new Color(192, 57, 43));
            resultLabel.setText("ERROR: Age and Percentage must be valid numbers.");
        }
    }

    private void clearForm() {
        nameField.setText("");   emailField.setText("");
        phoneField.setText("");  courseField.setText("");
        ageField.setText("");    pctField.setText("");
        genderBox.setSelectedIndex(0);
        resultLabel.setText(" ");
    }
}
