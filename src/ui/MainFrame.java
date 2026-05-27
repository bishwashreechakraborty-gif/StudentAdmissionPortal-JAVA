package ui;

import service.AdmissionService;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private AdmissionService service;
    private JPanel contentPanel;
    private CardLayout cardLayout;

    private ViewStudentsPanel viewPanel;
    private StatsPanel statsPanel;
    private UpdateStatusPanel updatePanel;
    private DeleteStudentPanel deletePanel;

    public MainFrame() {
        service = new AdmissionService();
        initUI();
    }

    private void initUI() {
        setTitle("Student Admission Portal v1.0");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(1050, 670);
        setMinimumSize(new Dimension(900, 560));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Save data when window is closed
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                service.saveData();
                dispose();
            }
        });

        add(createHeader(),  BorderLayout.NORTH);
        add(createSidebar(), BorderLayout.WEST);

        // Build all panels
        cardLayout   = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        statsPanel  = new StatsPanel(service);
        RegisterPanel registerPanel = new RegisterPanel(service);
        viewPanel   = new ViewStudentsPanel(service);
        SearchPanel searchPanel = new SearchPanel(service);
        updatePanel = new UpdateStatusPanel(service, viewPanel);
        deletePanel = new DeleteStudentPanel(service, viewPanel);

        contentPanel.add(statsPanel,    "STATS");
        contentPanel.add(registerPanel, "REGISTER");
        contentPanel.add(viewPanel,     "VIEW");
        contentPanel.add(searchPanel,   "SEARCH");
        contentPanel.add(updatePanel,   "UPDATE");
        contentPanel.add(deletePanel,   "DELETE");

        add(contentPanel, BorderLayout.CENTER);
        cardLayout.show(contentPanel, "STATS");
    }

    // ── Header bar ────────────────────────────────────────────────────────────
    private JPanel createHeader() {
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 22, 14));
        header.setBackground(new Color(25, 55, 109));
        header.setPreferredSize(new Dimension(0, 58));

        JLabel icon  = new JLabel("🎓");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));

        JLabel title = new JLabel("Student Admission Portal");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 19));

        header.add(icon);
        header.add(title);
        return header;
    }

    // ── Sidebar ───────────────────────────────────────────────────────────────
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(22, 36, 71));
        sidebar.setPreferredSize(new Dimension(195, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));

        String[][] items = {
            {"📊", "Dashboard",     "STATS"},
            {"📝", "Register",      "REGISTER"},
            {"👥", "View All",      "VIEW"},
            {"🔍", "Search",        "SEARCH"},
            {"✅", "Update Status", "UPDATE"},
            {"🗑", "Delete Record", "DELETE"},
        };
        for (String[] item : items) {
            sidebar.add(navButton(item[0] + "  " + item[1], item[2]));
            sidebar.add(Box.createRigidArea(new Dimension(0, 3)));
        }
        sidebar.add(Box.createVerticalGlue());
        return sidebar;
    }

    private JButton navButton(String text, String card) {
        JButton btn = new JButton(text);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(195, 46));
        btn.setPreferredSize(new Dimension(195, 46));
        btn.setBackground(new Color(22, 36, 71));
        btn.setForeground(new Color(170, 195, 240));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(0, 18, 0, 0));

        Color hoverBg  = new Color(45, 70, 130);
        Color normalBg = new Color(22, 36, 71);

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(hoverBg); btn.setForeground(Color.WHITE);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(normalBg); btn.setForeground(new Color(170, 195, 240));
            }
        });

        btn.addActionListener(e -> {
            cardLayout.show(contentPanel, card);
            // Refresh data-dependent panels when navigating to them
            switch (card) {
                case "STATS"    -> statsPanel.refresh();
                case "VIEW"     -> viewPanel.refresh();
                case "UPDATE"   -> updatePanel.refresh();
                case "DELETE"   -> deletePanel.refresh();
            }
        });
        return btn;
    }
}
