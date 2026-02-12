package ui;

import util.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class IssueBook extends JFrame {

    private JTextField txtSerialNo;
    private JTextField txtMembershipId;
    private JButton btnIssue;
    private JLabel lblMessage;

    public IssueBook() {

        setTitle("Issue Book");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel("Issue Book", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        txtSerialNo = new JTextField();
        txtMembershipId = new JTextField();
        btnIssue = new JButton("Issue Book");
        lblMessage = new JLabel("");
        lblMessage.setForeground(Color.RED);

        panel.add(new JLabel("Book Serial No:"));
        panel.add(txtSerialNo);

        panel.add(new JLabel("Membership ID:"));
        panel.add(txtMembershipId);

        panel.add(new JLabel(""));
        panel.add(btnIssue);

        panel.add(new JLabel(""));
        panel.add(lblMessage);

        add(panel, BorderLayout.CENTER);

        btnIssue.addActionListener(e -> issueBook());
    }

    private void issueBook() {

        String serialNo = txtSerialNo.getText().trim();
        String membershipId = txtMembershipId.getText().trim();

        if (serialNo.isEmpty() || membershipId.isEmpty()) {
            lblMessage.setText("All fields are required.");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            // Check membership active
            String checkMember = "SELECT status FROM memberships WHERE membership_id=?";
            PreparedStatement pst1 = con.prepareStatement(checkMember);
            pst1.setInt(1, Integer.parseInt(membershipId));
            ResultSet rs1 = pst1.executeQuery();

            if (!rs1.next() || !rs1.getString("status").equals("ACTIVE")) {
                lblMessage.setText("Membership not active.");
                return;
            }

            // Check book availability
            String checkBook = "SELECT status FROM books WHERE serial_no=?";
            PreparedStatement pst2 = con.prepareStatement(checkBook);
            pst2.setString(1, serialNo);
            ResultSet rs2 = pst2.executeQuery();

            if (!rs2.next() || !rs2.getString("status").equals("AVAILABLE")) {
                lblMessage.setText("Book not available.");
                return;
            }

            // Insert pending request

            String insertRequest = "INSERT INTO issues (serial_no, membership_id, status) VALUES (?, ?, 'Pending')";
            PreparedStatement pst3 = con.prepareStatement(insertRequest);
            pst3.setString(1, serialNo);
            pst3.setInt(2, Integer.parseInt(membershipId));

            pst3.executeUpdate();

            // Update book status
            String updateBook = "UPDATE books SET status='ISSUED' WHERE serial_no=?";
            PreparedStatement pst4 = con.prepareStatement(updateBook);
            pst4.setString(1, serialNo);
            pst4.executeUpdate();

            lblMessage.setForeground(Color.GREEN);
            lblMessage.setText("Book request submitted (Pending Approval).");

            txtSerialNo.setText("");
            txtMembershipId.setText("");

        } catch (Exception ex) {
            lblMessage.setForeground(Color.RED);
            lblMessage.setText("Error submitting request.");
            ex.printStackTrace();
        }
    }
}
