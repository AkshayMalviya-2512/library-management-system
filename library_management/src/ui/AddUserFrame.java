package ui;

import util.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AddUserFrame extends JFrame {

    private JComboBox<Integer> cmbMembershipId;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnCreate;

    public AddUserFrame() {

        setTitle("Add User");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
        loadAvailableMemberships();

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void initComponents() {

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Create User Account", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        cmbMembershipId = new JComboBox<>();
        txtUsername = new JTextField(15);
        txtPassword = new JPasswordField(15);
        btnCreate = new JButton("Create User");

        panel.add(new JLabel("Select Membership ID:"));
        panel.add(cmbMembershipId);

        panel.add(new JLabel("Username:"));
        panel.add(txtUsername);

        panel.add(new JLabel("Password:"));
        panel.add(txtPassword);

        panel.add(new JLabel(""));
        panel.add(btnCreate);

        add(panel, BorderLayout.CENTER);

        btnCreate.addActionListener(e -> createUser());
    }

    private void loadAvailableMemberships() {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT membership_id FROM memberships " +
                    "WHERE membership_id NOT IN " +
                    "(SELECT membership_id FROM users WHERE membership_id IS NOT NULL)";

            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                cmbMembershipId.addItem(rs.getInt("membership_id"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading memberships.");
        }
    }

    private void createUser() {

        if (cmbMembershipId.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "No available memberships.");
            return;
        }

        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        int membershipId = (Integer) cmbMembershipId.getSelectedItem();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            String insert =
                    "INSERT INTO users (username, password, role, membership_id) " +
                    "VALUES (?, ?, 'USER', ?)";

            PreparedStatement pst = con.prepareStatement(insert);

            pst.setString(1, username);
            pst.setString(2, password);
            pst.setInt(3, membershipId);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "User created successfully!");

            txtUsername.setText("");
            txtPassword.setText("");
            cmbMembershipId.removeItem(membershipId);

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error creating user. Username may already exist.");
        }
    }
}
