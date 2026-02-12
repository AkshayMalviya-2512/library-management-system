package ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame{
    private JPanel sidePanel, topPanel, contentPanel;
    private JButton btnBooks, btnMembers, btnIssue, btnReturn, btnLogout;

    public DashboardFrame() {
        setTitle("Library Management System - Dashboard");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initComponents();
        setVisible(true);
    }

    private void initComponents() {

        // ===== TOP PANEL =====
        topPanel = new JPanel();
        topPanel.setBackground(new Color(33, 150, 243));
        topPanel.setPreferredSize(new Dimension(900, 60));

        JLabel title = new JLabel("Library Management System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        topPanel.add(title);
        add(topPanel, BorderLayout.NORTH);


        // ===== SIDE PANEL =====
        sidePanel = new JPanel();
        sidePanel.setLayout(new GridLayout(6, 1, 10, 10));
        sidePanel.setBackground(new Color(240, 240, 240));
        sidePanel.setPreferredSize(new Dimension(200, 600));

        btnBooks = new JButton("Manage Books");
        btnMembers = new JButton("Manage Members");
        btnIssue = new JButton("Issue Book");
        btnReturn = new JButton("Return Book");
        btnLogout = new JButton("Logout");

        sidePanel.add(btnBooks);
        sidePanel.add(btnMembers);
        sidePanel.add(btnIssue);
        sidePanel.add(btnReturn);
        sidePanel.add(btnLogout);

        add(sidePanel, BorderLayout.WEST);


        // ===== CONTENT PANEL =====
        contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        add(contentPanel, BorderLayout.CENTER);


        // ===== BUTTON ACTIONS =====

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        btnBooks.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Books Page Coming Next");
        });

        btnMembers.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Members Page Coming Next");
        });

        btnIssue.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Issue Page Coming Next");
        });

        btnReturn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Return Page Coming Next");
        });
    }
}
