package ui;

import util.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UpdateUserFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole;
    private JButton btnSearch, btnUpdate;
    private JLabel lblMessage;

    public UpdateUserFrame() {

        setTitle("Update User");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel("Update User", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();
        cmbRole = new JComboBox<>(new String[]{"ADMIN", "USER"});

        btnSearch = new JButton("Search");
        btnUpdate = new JButton("Update");

        lblMessage = new JLabel("");
        lblMessage.setForeground(Color.RED);

        panel.add(new JLabel("Username *"));
        panel.add(txtUsername);

        panel.add(new JLabel(""));
        panel.add(btnSearch);

        panel.add(new JLabel("Password"));
        panel.add(txtPassword);

        panel.add(new JLabel("Role"));
        panel.add(cmbRole);

        panel.add(new JLabel(""));
        panel.add(btnUpdate);

        panel.add(new JLabel(""));
        panel.add(lblMessage);

        add(panel, BorderLayout.CENTER);

        btnSearch.addActionListener(e -> searchUser());
        btnUpdate.addActionListener(e -> updateUser());
    }

    private void searchUser() {

        String username = txtUsername.getText().trim();

        if (username.isEmpty()) {
            lblMessage.setText("Username required.");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM users WHERE username=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, username);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                txtPassword.setText(rs.getString("password"));
                cmbRole.setSelectedItem(rs.getString("role"));
                lblMessage.setText("");

            } else {
                lblMessage.setText("User not found.");
            }

        } catch (Exception ex) {
            lblMessage.setText("Error searching user.");
        }
    }

    private void updateUser() {

        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String role = cmbRole.getSelectedItem().toString();

        if (username.isEmpty() || password.isEmpty()) {
            lblMessage.setText("All fields are mandatory.");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();
            String sql = "UPDATE users SET password=?, role=? WHERE username=?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, password);
            pst.setString(2, role);
            pst.setString(3, username);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                lblMessage.setForeground(Color.GREEN);
                lblMessage.setText("User updated successfully.");
            } else {
                lblMessage.setForeground(Color.RED);
                lblMessage.setText("User not found.");
            }

        } catch (Exception ex) {
            lblMessage.setText("Error updating user.");
        }
    }
}
