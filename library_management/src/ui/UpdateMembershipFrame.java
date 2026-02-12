package ui;

import util.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class UpdateMembershipFrame extends JFrame {

    private JTextField txtMembershipId, txtFirstName, txtLastName, txtContact, txtAddress;
    private JLabel lblStatus, lblEndDate, lblMessage;
    private JButton btnSearch, btnExtend6M, btnExtend1Y, btnCancel;

    public UpdateMembershipFrame() {

        setTitle("Update Membership");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel("Update Membership", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(10, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        txtMembershipId = new JTextField();
        txtFirstName = new JTextField();
        txtLastName = new JTextField();
        txtContact = new JTextField();
        txtAddress = new JTextField();

        lblStatus = new JLabel("-");
        lblEndDate = new JLabel("-");
        lblMessage = new JLabel("");
        lblMessage.setForeground(Color.RED);

        btnSearch = new JButton("Search");
        btnExtend6M = new JButton("Extend 6 Months");
        btnExtend1Y = new JButton("Extend 1 Year");
        btnCancel = new JButton("Cancel Membership");

        panel.add(new JLabel("Membership ID *"));
        panel.add(txtMembershipId);

        panel.add(new JLabel(""));
        panel.add(btnSearch);

        panel.add(new JLabel("First Name"));
        panel.add(txtFirstName);

        panel.add(new JLabel("Last Name"));
        panel.add(txtLastName);

        panel.add(new JLabel("Contact"));
        panel.add(txtContact);

        panel.add(new JLabel("Address"));
        panel.add(txtAddress);

        panel.add(new JLabel("Status"));
        panel.add(lblStatus);

        panel.add(new JLabel("End Date"));
        panel.add(lblEndDate);

        panel.add(btnExtend6M);
        panel.add(btnExtend1Y);

        panel.add(btnCancel);
        panel.add(lblMessage);

        add(panel, BorderLayout.CENTER);

        btnSearch.addActionListener(e -> searchMembership());
        btnExtend6M.addActionListener(e -> extendMembership(6));
        btnExtend1Y.addActionListener(e -> extendMembership(12));
        btnCancel.addActionListener(e -> cancelMembership());
    }

    private void searchMembership() {

        try {
            int id = Integer.parseInt(txtMembershipId.getText().trim());

            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM memberships WHERE membership_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                txtFirstName.setText(rs.getString("first_name"));
                txtLastName.setText(rs.getString("last_name"));
                txtContact.setText(rs.getString("contact_number"));
                txtAddress.setText(rs.getString("address"));
                lblStatus.setText(rs.getString("status"));
                lblEndDate.setText(rs.getDate("end_date").toString());

                lblMessage.setText("");

            } else {
                lblMessage.setText("Membership not found.");
            }

        } catch (Exception ex) {
            lblMessage.setText("Invalid Membership ID.");
        }
    }

    private void extendMembership(int months) {

        try {
            int id = Integer.parseInt(txtMembershipId.getText().trim());

            LocalDate newEndDate = LocalDate.parse(lblEndDate.getText()).plusMonths(months);

            Connection con = DBConnection.getConnection();
            String sql = "UPDATE memberships SET end_date=? WHERE membership_id=?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setDate(1, Date.valueOf(newEndDate));
            pst.setInt(2, id);

            pst.executeUpdate();

            lblEndDate.setText(newEndDate.toString());
            lblMessage.setForeground(Color.GREEN);
            lblMessage.setText("Membership extended successfully.");

        } catch (Exception ex) {
            lblMessage.setForeground(Color.RED);
            lblMessage.setText("Error extending membership.");
        }
    }

    private void cancelMembership() {

        try {
            int id = Integer.parseInt(txtMembershipId.getText().trim());

            Connection con = DBConnection.getConnection();
            String sql = "UPDATE memberships SET status='INACTIVE' WHERE membership_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            pst.executeUpdate();

            lblStatus.setText("INACTIVE");
            lblMessage.setForeground(Color.GREEN);
            lblMessage.setText("Membership cancelled.");

        } catch (Exception ex) {
            lblMessage.setForeground(Color.RED);
            lblMessage.setText("Error cancelling membership.");
        }
    }
}
