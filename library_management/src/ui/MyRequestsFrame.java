package ui;

import util.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MyRequestsFrame extends JFrame {

    private int membershipId;
    private JTable table;
    private DefaultTableModel model;

    public MyRequestsFrame(int membershipId) {

        this.membershipId = membershipId;

        setTitle("My Requests");
        setSize(900, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
        loadMyRequests();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel("My Book Requests", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        String[] columns = {
                "Serial No",
                "Book Name",
                "Issue Date",
                "Return Date",
                "Actual Return",
                "Status",
                "Fine"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void loadMyRequests() {

        model.setRowCount(0);

        String query =
                "SELECT i.serial_no, b.name, i.issue_date, i.return_date, " +
                "i.actual_return_date, i.status, i.fine " +
                "FROM issues i " +
                "JOIN books b ON i.serial_no = b.serial_no " +
                "WHERE i.membership_id = ? " +
                "ORDER BY i.issue_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, membershipId);

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    model.addRow(new Object[]{
                            rs.getString("serial_no"),
                            rs.getString("name"),
                            rs.getDate("issue_date"),
                            rs.getDate("return_date"),
                            rs.getDate("actual_return_date"),
                            rs.getString("status"),
                            rs.getDouble("fine")
                    });
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading requests.");
        }
    }
}
