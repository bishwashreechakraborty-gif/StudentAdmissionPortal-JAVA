package ui;

import model.Student;
import service.AdmissionService;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DeleteStudentPanel extends JPanel {

    private AdmissionService service;
    private ViewStudentsPanel viewPanel;

    private JComboBox<String> studentCombo;
    private JLabel resultLabel, infoLabel;

    public DeleteStudentPanel(AdmissionService service, ViewStudentsPanel viewPanel) {
        this.service   = service;
        this.viewPanel = viewPanel;
        setBackground(new Color(240, 244, 252));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // ── Title ─────────────────────────────────────────────────────────────
        JLabel title = new JLabel("Delete Student Record");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(25, 55, 109));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        // ── Card ──────────────────────────────────────────────────────────────
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 235), 1, true),
                BorderFactory.createEmptyBorder(28, 32, 28, 32)));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(10, 8, 10, 8);
        gc.fill   = GridBagConstraints.HORIZONTAL;
        gc.anchor = GridBagConstraints.WEST;

        // Warning banner
        JPanel warnBanner = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        warnBanner.setBackground(new Color(253, 243, 207));
        warnBanner.setBorder(BorderFactory.createLineBorder(new Color(243, 196, 60), 1, true));
        JLabel warnLbl = new JLabel("⚠  This action is permanent and cannot be undone.");
        warnLbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        warnLbl.setForeground(new Color(130, 90, 20));
        warnBanner.add(warnLbl);
        gc.gridx = 0; gc.gridy = 0; gc.gridwidth = 2; gc.weightx = 1;
        card.add(warnBanner, gc);

        // Row 1 – student selector
        gc.gridwidth = 1; gc.weightx = 0;
        gc.gridx = 0; gc.gridy = 1;
        card.add(fieldLabel("Select Student:"), gc);
        studentCombo = new JComboBox<>();
        studentCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        studentCombo.setBackground(Color.WHITE);
        studentCombo.setPreferredSize(new Dimension(310, 32));
        studentCombo.addActionListener(e -> refreshInfo());
        gc.gridx = 1; gc.weightx = 1;
        card.add(studentCombo, gc);

        // Row 2 – student info
        gc.gridx = 0; gc.gridy = 2; gc.gridwidth = 2;
        infoLabel = new JLabel(" ");
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        infoLabel.setForeground(Color.GRAY);
        card.add(infoLabel, gc);

        // Row 3 – Delete button
        JButton deleteBtn = new JButton("  🗑  Delete Record  ");
        deleteBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        deleteBtn.setBackground(new Color(192, 57, 43));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFocusPainted(false);
        deleteBtn.setBorderPainted(false);
        deleteBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        deleteBtn.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
        deleteBtn.addActionListener(e -> handleDelete());
        gc.gridx = 0; gc.gridy = 3; gc.gridwidth = 2;
        gc.fill  = GridBagConstraints.NONE; gc.anchor = GridBagConstraints.WEST;
        gc.insets = new Insets(18, 8, 8, 8);
        card.add(deleteBtn, gc);

        // Row 4 – result
        resultLabel = new JLabel(" ");
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        gc.gridy = 4; gc.fill = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(4, 8, 4, 8);
        card.add(resultLabel, gc);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        wrapper.setOpaque(false);
        wrapper.add(card);
        add(wrapper, BorderLayout.CENTER);

        refresh();
    }

    public void refresh() {
        studentCombo.removeAllItems();
        List<Student> list = service.getAllStudents();
        for (Student s : list) {
            studentCombo.addItem(s.getStudentId() + " – " + s.getName());
        }
        refreshInfo();
        resultLabel.setText(" ");
    }

    private void refreshInfo() {
        String selected = (String) studentCombo.getSelectedItem();
        if (selected == null) { infoLabel.setText(" "); return; }
        String id = selected.split(" – ")[0].trim();
        Student s = service.findById(id);
        if (s != null) {
            infoLabel.setText("Course: " + s.getCourse()
                + "   |   Status: " + s.getStatus()
                + "   |   Email: " + s.getEmail());
        }
    }

    private void handleDelete() {
        String selected = (String) studentCombo.getSelectedItem();
        if (selected == null) {
            resultLabel.setForeground(new Color(192, 57, 43));
            resultLabel.setText("No student selected.");
            return;
        }
        String id = selected.split(" – ")[0].trim();
        Student s = service.findById(id);

        // Confirmation dialog
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to permanently delete:\n\n"
                        + "  " + (s != null ? s.getName() : id) + "  (" + id + ")\n\n"
                        + "This cannot be undone.",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (choice != JOptionPane.YES_OPTION) return;

        String result = service.deleteStudent(id);
        if (result.startsWith("SUCCESS")) {
            resultLabel.setForeground(new Color(39, 174, 96));
            viewPanel.refresh();
            refresh();
        } else {
            resultLabel.setForeground(new Color(192, 57, 43));
        }
        resultLabel.setText(result);
    }

    private JLabel fieldLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        l.setForeground(new Color(60, 70, 90));
        return l;
    }
}
