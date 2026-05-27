package ui;

import service.AdmissionService;
import javax.swing.*;
import java.awt.*;

public class StatsPanel extends JPanel {

    private AdmissionService service;
    private JLabel totalLbl, approvedLbl, pendingLbl, rejectedLbl;

    public StatsPanel(AdmissionService service) {
        this.service = service;
        setBackground(new Color(240, 244, 252));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // ── Title ─────────────────────────────────────────────────────────────
        JLabel title = new JLabel("Dashboard Overview");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(25, 55, 109));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 24, 0));
        add(title, BorderLayout.NORTH);

        // ── Stat cards grid ───────────────────────────────────────────────────
        JPanel cardsPanel = new JPanel(new GridLayout(1, 4, 20, 0));
        cardsPanel.setOpaque(false);

        totalLbl    = new JLabel("0");
        approvedLbl = new JLabel("0");
        pendingLbl  = new JLabel("0");
        rejectedLbl = new JLabel("0");

        cardsPanel.add(statCard("Total Registered", totalLbl,    new Color(25, 55, 109),  "🎓"));
        cardsPanel.add(statCard("Approved",          approvedLbl, new Color(39, 174, 96),  "✅"));
        cardsPanel.add(statCard("Pending",           pendingLbl,  new Color(230, 126, 34), "⏳"));
        cardsPanel.add(statCard("Rejected",          rejectedLbl, new Color(192, 57, 43),  "❌"));

        add(cardsPanel, BorderLayout.CENTER);

        // ── Info note ─────────────────────────────────────────────────────────
        JLabel note = new JLabel("Use the sidebar to register, view, search, update or delete students.");
        note.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        note.setForeground(Color.GRAY);
        note.setBorder(BorderFactory.createEmptyBorder(24, 0, 0, 0));
        add(note, BorderLayout.SOUTH);

        refresh();
    }

    /** Build one stat card panel. */
    private JPanel statCard(String label, JLabel valueLabel, Color accent, String emoji) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 235), 1, true),
                BorderFactory.createEmptyBorder(22, 20, 22, 20)));

        JLabel iconLbl = new JLabel(emoji);
        iconLbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        iconLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 38));
        valueLabel.setForeground(accent);
        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(new Color(100, 110, 130));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Coloured bar at top of card
        JPanel bar = new JPanel();
        bar.setBackground(accent);
        bar.setPreferredSize(new Dimension(0, 5));
        bar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 5));
        bar.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(bar);
        card.add(Box.createRigidArea(new Dimension(0, 14)));
        card.add(iconLbl);
        card.add(Box.createRigidArea(new Dimension(0, 8)));
        card.add(valueLabel);
        card.add(Box.createRigidArea(new Dimension(0, 4)));
        card.add(lbl);

        return card;
    }

    /** Refresh the numbers from service. */
    public void refresh() {
        totalLbl.setText(String.valueOf(service.getTotalCount()));
        approvedLbl.setText(String.valueOf(service.getApprovedCount()));
        pendingLbl.setText(String.valueOf(service.getPendingCount()));
        rejectedLbl.setText(String.valueOf(service.getRejectedCount()));
    }
}
