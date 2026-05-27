package ui;

import model.Student;
import service.AdmissionService;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

public class SearchPanel extends JPanel {

    private AdmissionService service;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JRadioButton byId, byName;
    private JLabel statusLabel;

    private static final String[] COLUMNS = {
        "Student ID", "Name", "Email", "Phone", "Course", "Age", "Gender", "%", "Status"
    };

    public SearchPanel(AdmissionService service) {
        this.service = service;
        setBackground(new Color(240, 244, 252));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // ── Title ─────────────────────────────────────────────────────────────
        JLabel title = new JLabel("Search Students");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(25, 55, 109));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 18, 0));
        add(title, BorderLayout.NORTH);

        // ── Search bar card ───────────────────────────────────────────────────
        JPanel searchCard = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
        searchCard.setBackground(Color.WHITE);
        searchCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 235), 1, true),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)));

        byId   = new JRadioButton("Search by ID");
        byName = new JRadioButton("Search by Name");
        byId.setSelected(true);
        ButtonGroup bg = new ButtonGroup();
        bg.add(byId); bg.add(byName);
        styleRadio(byId); styleRadio(byName);

        searchField = new JTextField(24);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 230)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        searchField.addActionListener(e -> doSearch());

        JButton searchBtn = new JButton("Search");
        searchBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        searchBtn.setBackground(new Color(25, 55, 109));
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFocusPainted(false);
        searchBtn.setBorderPainted(false);
        searchBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchBtn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        searchBtn.addActionListener(e -> doSearch());

        JButton clearBtn = new JButton("Clear");
        clearBtn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        clearBtn.setBackground(new Color(230, 235, 245));
        clearBtn.setForeground(new Color(60, 70, 90));
        clearBtn.setFocusPainted(false);
        clearBtn.setBorderPainted(false);
        clearBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        clearBtn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        clearBtn.addActionListener(e -> {
            searchField.setText("");
            tableModel.setRowCount(0);
            statusLabel.setText(" ");
        });

        searchCard.add(byId); searchCard.add(byName);
        searchCard.add(searchField);
        searchCard.add(searchBtn);
        searchCard.add(clearBtn);

        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        statusLabel.setForeground(Color.GRAY);
        searchCard.add(statusLabel);

        add(searchCard, BorderLayout.CENTER);

        // ── Results table ─────────────────────────────────────────────────────
        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(tableModel);
        styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 235)));
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setPreferredSize(new Dimension(0, 300));

        // Wrap both into a vertical panel
        JPanel body = new JPanel(new BorderLayout(0, 16));
        body.setOpaque(false);
        body.add(searchCard, BorderLayout.NORTH);
        body.add(scroll, BorderLayout.CENTER);

        add(body, BorderLayout.CENTER);
    }

    private void doSearch() {
        tableModel.setRowCount(0);
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            statusLabel.setText("Please enter a search term.");
            statusLabel.setForeground(new Color(192, 57, 43));
            return;
        }

        List<Student> results;
        if (byId.isSelected()) {
            Student s = service.findById(query);
            results = s != null ? List.of(s) : List.of();
        } else {
            results = service.searchByName(query);
        }

        if (results.isEmpty()) {
            statusLabel.setText("No results found for \"" + query + "\".");
            statusLabel.setForeground(new Color(192, 57, 43));
        } else {
            statusLabel.setText(results.size() + " result(s) found.");
            statusLabel.setForeground(new Color(39, 174, 96));
            for (Student s : results) {
                tableModel.addRow(new Object[]{
                    s.getStudentId(), s.getName(), s.getEmail(), s.getPhone(),
                    s.getCourse(), s.getAge(), s.getGender(),
                    String.format("%.1f", s.getPercentage()), s.getStatus()
                });
            }
        }
    }

    private void styleRadio(JRadioButton rb) {
        rb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        rb.setBackground(Color.WHITE);
        rb.setFocusPainted(false);
    }

    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(30);
        table.setGridColor(new Color(230, 235, 245));
        table.setSelectionBackground(new Color(210, 225, 255));
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(new Color(25, 55, 109));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 36));
        header.setReorderingAllowed(false);
    }
}
