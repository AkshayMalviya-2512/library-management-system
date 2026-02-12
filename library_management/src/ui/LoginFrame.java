package ui;

import util.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginFrame() {

        setTitle("Library Management System - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initComponents();

        pack(); //  Auto size based on components
        setLocationRelativeTo(null); // Center on screen
        setResizable(false); // Prevent resize
    }

    private void initComponents() {

        setLayout(new BorderLayout(10, 10));

        //  Title
        JLabel title = new JLabel("Login", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        //  Form Panel
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        txtUsername = new JTextField(15);
        txtPassword = new JPasswordField(15);
        btnLogin = new JButton("Login");

        formPanel.add(new JLabel("Username:"));
        formPanel.add(txtUsername);

        formPanel.add(new JLabel("Password:"));
        formPanel.add(txtPassword);

        formPanel.add(new JLabel(""));
        formPanel.add(btnLogin);

        //  Wrapper Panel to prevent stretching
        JPanel wrapper = new JPanel();
        wrapper.add(formPanel);

        add(wrapper, BorderLayout.CENTER);

        btnLogin.addActionListener(e -> loginUser());
    }

    private void loginUser() {

        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.");
            return;
        }

        String query = "SELECT role, membership_id FROM users WHERE username=? AND password=?";

        try (Connection con = DBConnection.getConnection();
        PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, username);
            pst.setString(2, password);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {

                    String role = rs.getString("role");

                    if (role.equalsIgnoreCase("ADMIN")) {
                        new AdminHome(role).setVisible(true);
                    } else {
                        if (rs.getObject("membership_id") == null) {
                            JOptionPane.showMessageDialog(this, "User membership not linked.");
                            return;
                        }

                        int membershipId = rs.getInt("membership_id");
                        new UserHome(membershipId).setVisible(true);
                    }

                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Username or Password.");
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error.");
        }

        txtPassword.setText(""); // Clear password after attempt
    }
}
