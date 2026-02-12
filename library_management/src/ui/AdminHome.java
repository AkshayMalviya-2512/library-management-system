package ui;

import javax.swing.*;
import java.awt.*;

public class AdminHome extends JFrame{

    private JButton btnMaintenance, btnReports, btnTransactions, btnLogout;
    private String role;

    public AdminHome(String role) {
        this.role=role;
        setTitle("Admin Dashboard - Library Management System");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initComponents();

        setVisible(true);
    }

    private void initComponents(){

        // ===== Title Panel =====
        JPanel topPanel = new JPanel();
        JLabel lblTitle = new JLabel("Admin Home");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        topPanel.add(lblTitle);
        add(topPanel, BorderLayout.NORTH);

        // ===== Center Panel =====
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(4, 1, 15, 15));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));

        btnMaintenance = new JButton("Maintenance");
        btnReports = new JButton("Reports");
        btnTransactions = new JButton("Transactions");
        btnLogout = new JButton("Logout");

        centerPanel.add(btnMaintenance);
        centerPanel.add(btnReports);
        centerPanel.add(btnTransactions);
        centerPanel.add(btnLogout);

        add(centerPanel, BorderLayout.CENTER);

        // ===== Button Actions =====

        btnMaintenance.addActionListener(e -> {
            new MaintenanceFrame().setVisible(true);
        });

        btnReports.addActionListener(e -> {
            new ReportsFrame(role).setVisible(true);
        });

        btnTransactions.addActionListener(e -> {
            new TransactionsMenuFrame().setVisible(true);
        });

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
    }
    
}
