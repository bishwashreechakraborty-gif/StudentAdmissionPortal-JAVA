package ui;

import model.Student;
import service.AdmissionService;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class UpdateStatusPanel extends JPanel {

    private AdmissionService service;
    private ViewStudentsPanel viewPanel;

    private JComboBox<String> studentCombo;
    private JComboBox<String> statusCombo;
    private JLabel resultLabel, currentStatusLabel;

    public UpdateStatusPanel(AdmissionService service, ViewStudentsPanel viewPanel) {
        this.service   = service;
        this.viewPanel = viewPanel;
        setBackground(new Color(240, 244, 252));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // ── Title ─────────────────────────────────────────────────────────────
        JLabel title = new JLabel("Update Admission Status");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(25, 55, 109));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        // ── Card ──────────────────────────────────────────────────────────────
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setMaximumSize(new Dimension(520, 260));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 235), 1, true),
                BorderFactory.createEmptyBorder(28, 32, 28, 32)));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets  = new Insets(10, 8, 10, 8);
        gc.fill    = GridBagConstraints.HORIZONTAL;
        gc.anchor  = GridBagConstraints.WEST;

        // Row 0 – student selector
        gc.gridx = 0; gc.gridy = 0; gc.weightx = 0;
        card.add(fieldLabel("Select Student:"), gc);
        studentCombo = new JComboBox<>();
        studentCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        studentCombo.setBackground(Color.WHITE);
        studentCombo.setPreferredSize(new Dimension(310, 32));
        studentCombo.addActionListener(e -> updateCurrentStatus());
        gc.gridx = 1; gc.weightx = 1;
        card.add(studentCombo, gc);

        // Row 1 – current status (read only)
        gc.gridx = 0; gc.gridy = 1; gc.weightx = 0;
        card.add(fieldLabel("Current Status:"), gc);
        currentStatusLabel = new JLabel("—");
        currentStatusLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        currentStatusLabel.setForeground(new Color(230, 126, 34));
        gc.gridx = 1; gc.weightx = 1;
        card.add(currentStatusLabel, gc);

        // Row 2 – new status
        gc.gridx = 0; gc.gridy = 2; gc.weightx = 0;
        card.add(fieldLabel("New Status:"), gc);
        statusCombo = new JComboBox<>(new String[]{"APPROVED", "PENDING", "REJECTED"});
        statusCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        statusCombo.setBackground(Color.WHITE);
        gc.gridx = 1; gc.weightx = 1;
        card.add(statusCombo, gc);

        // Row 3 – Update button
        JButton updateBtn = new JButton("  Update Status  ");
        updateBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        updateBtn.setBackground(new Color(25, 55, 109));
        updateBtn.setForeground(Color.WHITE);
        updateBtn.setFocusPainted(false);
        updateBtn.setBorderPainted(false);
        updateBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        updateBtn.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
        updateBtn.addActionListener(e -> handleUpdate());
        gc.gridx = 0; gc.gridy = 3; gc.gridwidth = 2;
        gc.fill  = GridBagConstraints.NONE; gc.anchor = GridBagConstraints.WEST;
        gc.insets = new Insets(18, 8, 8, 8);
        card.add(updateBtn, gc);

        // Row 4 – result
        resultLabel = new JLabel(" ");
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        gc.gridy = 4; gc.fill = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(4, 8, 4, 8);
        card.add(resultLabel, gc);

        // Wrap card so it doesn't stretch vertically
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        wrapper.setOpaque(false);
        wrapper.add(card);
        add(wrapper, BorderLayout.CENTER);

        refresh();
    }

    /** Reload the student combo from service. Called when navigating here. */
    public void refresh() {
        studentCombo.removeAllItems();
        List<Student> list = service.getAllStudents();
        for (Student s : list) {
            studentCombo.addItem(s.getStudentId() + " – " + s.getName());
        }
        updateCurrentStatus();
    }

    private void updateCurrentStatus() {
        String selected = (String) studentCombo.getSelectedItem();
        if (selected == null) { currentStatusLabel.setText("—"); return; }
        String id = selected.split(" – ")[0].trim();
        Student s = service.findById(id);
        if (s != null) {
            currentStatusLabel.setText(s.getStatus());
            currentStatusLabel.setForeground(switch (s.getStatus()) {
                case "APPROVED" -> new Color(39, 174, 96);
                case "REJECTED" -> new Color(192, 57, 43);
                default         -> new Color(230, 126, 34);
            });
        }
    }

    private void handleUpdate() {
        String selected = (String) studentCombo.getSelectedItem();
        if (selected == null) {
            resultLabel.setForeground(new Color(192, 57, 43));
            resultLabel.setText("No student selected.");
            return;
        }
        String id     = selected.split(" – ")[0].trim();
        String status = (String) statusCombo.getSelectedItem();
        String result = service.updateStatus(id, status);

        if (result.startsWith("SUCCESS")) {
            resultLabel.setForeground(new Color(39, 174, 96));
            viewPanel.refresh(); // keep View All table in sync
            updateCurrentStatus();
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
