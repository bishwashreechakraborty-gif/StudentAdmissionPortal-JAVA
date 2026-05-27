package ui;

import model.Student;
import service.AdmissionService;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

public class ViewStudentsPanel extends JPanel {

    private AdmissionService service;
    private DefaultTableModel tableModel;
    private JLabel countLabel;

    private static final String[] COLUMNS = {
        "Student ID", "Name", "Email", "Phone", "Course", "Age", "Gender", "%", "Status"
    };

    public ViewStudentsPanel(AdmissionService service) {
        this.service = service;
        setBackground(new Color(240, 244, 252));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // ── Title row ─────────────────────────────────────────────────────────
        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);
        topRow.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));

        JLabel title = new JLabel("All Students");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(25, 55, 109));
        topRow.add(title, BorderLayout.WEST);

        countLabel = new JLabel();
        countLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        countLabel.setForeground(Color.GRAY);
        topRow.add(countLabel, BorderLayout.EAST);

        add(topRow, BorderLayout.NORTH);

        // ── Table ─────────────────────────────────────────────────────────────
        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable table = new JTable(tableModel);
        styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 235)));
        scroll.getViewport().setBackground(Color.WHITE);
        add(scroll, BorderLayout.CENTER);

        // ── Refresh button ────────────────────────────────────────────────────
        JButton refreshBtn = new JButton("↻  Refresh");
        refreshBtn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        refreshBtn.setBackground(new Color(230, 235, 245));
        refreshBtn.setForeground(new Color(60, 70, 90));
        refreshBtn.setFocusPainted(false);
        refreshBtn.setBorderPainted(false);
        refreshBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        refreshBtn.setBorder(BorderFactory.createEmptyBorder(7, 16, 7, 16));
        refreshBtn.addActionListener(e -> refresh());

        JPanel bottomRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 10));
        bottomRow.setOpaque(false);
        bottomRow.add(refreshBtn);
        add(bottomRow, BorderLayout.SOUTH);

        refresh();
    }

    /** Public refresh — called by MainFrame when navigating here. */
    public void refresh() {
        tableModel.setRowCount(0);
        List<Student> list = service.getAllStudents();
        for (Student s : list) {
            tableModel.addRow(new Object[]{
                s.getStudentId(), s.getName(), s.getEmail(), s.getPhone(),
                s.getCourse(), s.getAge(), s.getGender(),
                String.format("%.1f", s.getPercentage()), s.getStatus()
            });
        }
        countLabel.setText("Total: " + list.size() + " student(s)");
    }

    // ── Table styling ─────────────────────────────────────────────────────────
    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(30);
        table.setGridColor(new Color(230, 235, 245));
        table.setShowVerticalLines(true);
        table.setSelectionBackground(new Color(210, 225, 255));
        table.setSelectionForeground(Color.BLACK);
        table.setIntercellSpacing(new Dimension(10, 0));
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        // Header
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(new Color(25, 55, 109));
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(0, 36));

        // Colour the Status column
        table.getColumnModel().getColumn(8).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean sel, boolean focus, int row, int col) {
                super.getTableCellRendererComponent(t, value, sel, focus, row, col);
                setHorizontalAlignment(CENTER);
                String status = value == null ? "" : value.toString();
                if (!sel) {
                    setForeground(switch (status) {
                        case "APPROVED" -> new Color(39, 174, 96);
                        case "REJECTED" -> new Color(192, 57, 43);
                        default         -> new Color(230, 126, 34);
                    });
                }
                setFont(getFont().deriveFont(Font.BOLD));
                return this;
            }
        });

        // Alternate row shading
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean sel, boolean focus, int row, int col) {
                // Let the Status renderer handle column 8
                if (col == 8) return table.getColumnModel().getColumn(8)
                        .getCellRenderer()
                        .getTableCellRendererComponent(t, value, sel, focus, row, col);
                super.getTableCellRendererComponent(t, value, sel, focus, row, col);
                if (!sel) setBackground(row % 2 == 0 ? Color.WHITE : new Color(246, 248, 254));
                return this;
            }
        });
    }
}
