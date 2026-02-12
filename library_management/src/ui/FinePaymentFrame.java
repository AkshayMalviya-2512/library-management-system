package ui;

import util.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FinePaymentFrame extends JFrame {

    private JTextField txtMembershipId;
    private JLabel lblFine;
    private JCheckBox chkPay;
    private JButton btnCheck, btnPay;
    private JLabel lblMessage;

    public FinePaymentFrame() {

        setTitle("Fine Payment");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel("Fine Payment", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        txtMembershipId = new JTextField();
        lblFine = new JLabel("₹0");
        chkPay = new JCheckBox("Pay Fine");
        btnCheck = new JButton("Check Fine");
        btnPay = new JButton("Confirm Payment");
        lblMessage = new JLabel("");
        lblMessage.setForeground(Color.RED);

        panel.add(new JLabel("Membership ID:"));
        panel.add(txtMembershipId);

        panel.add(new JLabel(""));
        panel.add(btnCheck);

        panel.add(new JLabel("Fine Pending:"));
        panel.add(lblFine);

        panel.add(new JLabel(""));
        panel.add(chkPay);

        panel.add(new JLabel(""));
        panel.add(btnPay);

        panel.add(new JLabel(""));
        panel.add(lblMessage);

        add(panel, BorderLayout.CENTER);

        btnCheck.addActionListener(e -> checkFine());
        btnPay.addActionListener(e -> payFine());
    }

    private void checkFine() {

        String membershipId = txtMembershipId.getText().trim();

        if (membershipId.isEmpty()) {
            lblMessage.setText("Membership ID required.");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();
            String sql = "SELECT fine_pending FROM memberships WHERE membership_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(membershipId));

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                double fine = rs.getDouble("fine_pending");
                lblFine.setText("₹" + fine);
                lblMessage.setText("");
            } else {
                lblMessage.setText("Membership not found.");
            }

        } catch (Exception ex) {
            lblMessage.setText("Error checking fine.");
        }
    }

    private void payFine() {

        if (!chkPay.isSelected()) {
            lblMessage.setText("Please select Pay Fine checkbox.");
            return;
        }

        String membershipId = txtMembershipId.getText().trim();

        try {

            Connection con = DBConnection.getConnection();
            String sql = "UPDATE memberships SET fine_pending=0 WHERE membership_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(membershipId));

            int rows = pst.executeUpdate();

            if (rows > 0) {
                lblFine.setText("₹0");
                lblMessage.setForeground(Color.GREEN);
                lblMessage.setText("Fine paid successfully.");
                chkPay.setSelected(false);
            } else {
                lblMessage.setText("Membership not found.");
            }

        } catch (Exception ex) {
            lblMessage.setText("Error processing payment.");
        }
    }
}
