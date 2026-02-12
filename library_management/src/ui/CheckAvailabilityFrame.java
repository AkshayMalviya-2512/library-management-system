package ui;

import util.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CheckAvailabilityFrame extends JFrame {

    private JTextField txtBookName;
    private JButton btnSearch;
    private JTable table;
    private DefaultTableModel model;

    public CheckAvailabilityFrame() {

        setTitle("Check Book Availability");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        //  Title
        JLabel title = new JLabel("Search Book Availability", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        //  Top Panel (Search Area)
        JPanel topPanel = new JPanel();

        txtBookName = new JTextField(20);
        btnSearch = new JButton("Search");

        topPanel.add(new JLabel("Enter Book Name: "));
        topPanel.add(txtBookName);
        topPanel.add(btnSearch);

        add(topPanel, BorderLayout.SOUTH);

        //  Table Setup
        String[] columns = {"Serial No", "Name", "Author", "Category", "Status"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        //  Button Action
        btnSearch.addActionListener(e -> searchBook());
    }

    private void searchBook() {

        String bookName = txtBookName.getText().trim();

        if (bookName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Book Name");
            return;
        }

        model.setRowCount(0); // Clear previous results

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT serial_no, name, author, category, status FROM books WHERE name LIKE ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, "%" + bookName + "%");

            ResultSet rs = pst.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                model.addRow(new Object[]{
                        rs.getString("serial_no"),
                        rs.getString("name"),
                        rs.getString("author"),
                        rs.getString("category"),
                        rs.getString("status")
                });
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "No books found.");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error searching book.");
        }
    }
}
