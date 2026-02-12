package ui;

import util.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class ApproveRequestFrame extends JFrame {

    private JTable table;
    private JButton btnApprove;
    private JButton btnReject;

    public ApproveRequestFrame() {

        setTitle("Approve / Reject Requests");
        setSize(950, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
        loadPendingRequests();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);

        btnApprove = new JButton("Approve");
        btnReject = new JButton("Reject");

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnApprove);
        bottomPanel.add(btnReject);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        btnApprove.addActionListener(e -> approveRequest());
        btnReject.addActionListener(e -> rejectRequest());
    }

    private void loadPendingRequests() {

        try {

            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();

            String sql = "SELECT issue_id, serial_no, membership_id, status " +
                    "FROM issues WHERE status='PENDING'";

            ResultSet rs = stmt.executeQuery(sql);

            DefaultTableModel model = new DefaultTableModel();
            table.setModel(model);

            int columnCount = rs.getMetaData().getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                model.addColumn(rs.getMetaData().getColumnName(i));
            }

            while (rs.next()) {

                Object[] row = new Object[columnCount];

                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = rs.getObject(i);
                }

                model.addRow(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void approveRequest() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a request first.");
            return;
        }

        int issueId = Integer.parseInt(table.getValueAt(selectedRow, 0).toString());
        String serialNo = table.getValueAt(selectedRow, 1).toString();

        try {

            Connection con = DBConnection.getConnection();

            LocalDate today = LocalDate.now();
            LocalDate returnDate = today.plusDays(15);

            // Update issue
            String updateIssue = "UPDATE issues SET issue_date=?, return_date=?, status='ISSUED' WHERE issue_id=?";
            PreparedStatement pst1 = con.prepareStatement(updateIssue);
            pst1.setDate(1, Date.valueOf(today));
            pst1.setDate(2, Date.valueOf(returnDate));
            pst1.setInt(3, issueId);
            pst1.executeUpdate();

            // Update book status
            String updateBook = "UPDATE books SET status='ISSUED' WHERE serial_no=?";
            PreparedStatement pst2 = con.prepareStatement(updateBook);
            pst2.setString(1, serialNo);
            pst2.executeUpdate();

            JOptionPane.showMessageDialog(this, "Request Approved!");

            loadPendingRequests();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void rejectRequest() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a request first.");
            return;
        }

        int issueId = Integer.parseInt(table.getValueAt(selectedRow, 0).toString());

        try {

            Connection con = DBConnection.getConnection();

            String updateIssue = "UPDATE issues SET status='REJECTED' WHERE issue_id=?";
            PreparedStatement pst = con.prepareStatement(updateIssue);
            pst.setInt(1, issueId);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Request Rejected!");

            loadPendingRequests();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
