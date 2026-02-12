package ui;

import util.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class OverdueBooksReportFrame extends JFrame {

    private JTable table;

    public OverdueBooksReportFrame() {

        setTitle("Overdue Books Report");
        setSize(1000, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
        loadData();
    }

    private void initComponents() {

        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadData() {

        try {

            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();

            String sql = "SELECT i.issue_id, i.serial_no, b.name AS book_name, " +
                    "CONCAT(m.first_name, ' ', m.last_name) AS member_name, " +
                    "i.issue_date, i.return_date, i.fine " +
                    "FROM issues i " +
                    "JOIN books b ON i.serial_no = b.serial_no " +
                    "JOIN memberships m ON i.membership_id = m.membership_id " +
                    "WHERE i.actual_return_date IS NULL " +
                    "AND i.return_date < CURDATE()";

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
}
