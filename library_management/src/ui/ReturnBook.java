package ui;

import util.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReturnBook extends JFrame {

    private JTextField txtSerialNo;
    private JButton btnReturn;
    private JLabel lblMessage;

    public ReturnBook() {

        setTitle("Return Book");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel("Return Book", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        txtSerialNo = new JTextField();
        btnReturn = new JButton("Return Book");
        lblMessage = new JLabel("");
        lblMessage.setForeground(Color.RED);

        panel.add(new JLabel("Book Serial No:"));
        panel.add(txtSerialNo);

        panel.add(new JLabel(""));
        panel.add(btnReturn);

        panel.add(new JLabel(""));
        panel.add(lblMessage);

        add(panel, BorderLayout.CENTER);

        btnReturn.addActionListener(e -> returnBook());
    }

    private void returnBook() {

        String serialNo = txtSerialNo.getText().trim();

        if (serialNo.isEmpty()) {
            lblMessage.setText("Serial No required.");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            // Find active issue
            String findIssue = "SELECT issue_id, membership_id, issue_date FROM issues " +
                    "WHERE serial_no=? AND actual_return_date IS NULL";

            PreparedStatement pst1 = con.prepareStatement(findIssue);
            pst1.setString(1, serialNo);
            ResultSet rs = pst1.executeQuery();

            if (!rs.next()) {
                lblMessage.setText("No active issue found.");
                return;
            }

            int issueId = rs.getInt("issue_id");
            int membershipId = rs.getInt("membership_id");
            LocalDate issueDate = rs.getDate("issue_date").toLocalDate();
            LocalDate today = LocalDate.now();

            long daysBetween = ChronoUnit.DAYS.between(issueDate, today);

            double fine = 0;

            if (daysBetween > 15) {
                long extraDays = daysBetween - 15;
                fine = extraDays * 5;
            }

            // Update issue record
            String updateIssue = "UPDATE issues SET actual_return_date=?, fine=? WHERE issue_id=?";
            PreparedStatement pst2 = con.prepareStatement(updateIssue);
            pst2.setDate(1, Date.valueOf(today));
            pst2.setDouble(2, fine);
            pst2.setInt(3, issueId);
            pst2.executeUpdate();

            // Update book status
            String updateBook = "UPDATE books SET status='AVAILABLE' WHERE serial_no=?";
            PreparedStatement pst3 = con.prepareStatement(updateBook);
            pst3.setString(1, serialNo);
            pst3.executeUpdate();

            // Add fine to membership
            if (fine > 0) {
                String updateMember = "UPDATE memberships SET fine_pending = fine_pending + ? WHERE membership_id=?";
                PreparedStatement pst4 = con.prepareStatement(updateMember);
                pst4.setDouble(1, fine);
                pst4.setInt(2, membershipId);
                pst4.executeUpdate();
            }

            lblMessage.setForeground(Color.GREEN);
            lblMessage.setText("Book returned. Fine: ₹" + fine);

            txtSerialNo.setText("");

        } catch (Exception ex) {
            lblMessage.setForeground(Color.RED);
            lblMessage.setText("Error returning book.");
            ex.printStackTrace();
        }
    }
}
