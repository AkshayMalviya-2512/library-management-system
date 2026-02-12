package ui;

import util.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class UpdateBookFrame extends JFrame {

    private JTextField txtSerial, txtName, txtAuthor, txtCategory, txtCost;
    private JComboBox<String> cmbStatus;
    private JButton btnSearch, btnUpdate;
    private JLabel lblMessage;

    public UpdateBookFrame() {

        setTitle("Update Book / Movie");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel("Update Book / Movie", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(9, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        txtSerial = new JTextField();
        txtName = new JTextField();
        txtAuthor = new JTextField();
        txtCategory = new JTextField();
        txtCost = new JTextField();

        cmbStatus = new JComboBox<>(new String[]{"AVAILABLE", "ISSUED"});

        btnSearch = new JButton("Search");
        btnUpdate = new JButton("Update");

        lblMessage = new JLabel("");
        lblMessage.setForeground(Color.RED);

        panel.add(new JLabel("Serial Number *"));
        panel.add(txtSerial);

        panel.add(new JLabel(""));
        panel.add(btnSearch);

        panel.add(new JLabel("Name"));
        panel.add(txtName);

        panel.add(new JLabel("Author"));
        panel.add(txtAuthor);

        panel.add(new JLabel("Category"));
        panel.add(txtCategory);

        panel.add(new JLabel("Cost"));
        panel.add(txtCost);

        panel.add(new JLabel("Status"));
        panel.add(cmbStatus);

        panel.add(new JLabel(""));
        panel.add(btnUpdate);

        panel.add(new JLabel(""));
        panel.add(lblMessage);

        add(panel, BorderLayout.CENTER);

        btnSearch.addActionListener(e -> searchBook());
        btnUpdate.addActionListener(e -> updateBook());
    }

    private void searchBook() {

        String serial = txtSerial.getText().trim();

        if (serial.isEmpty()) {
            lblMessage.setText("Serial number required.");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM books WHERE serial_no=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, serial);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                txtName.setText(rs.getString("name"));
                txtAuthor.setText(rs.getString("author"));
                txtCategory.setText(rs.getString("category"));
                txtCost.setText(rs.getString("cost"));
                cmbStatus.setSelectedItem(rs.getString("status"));

                lblMessage.setText("");

            } else {
                lblMessage.setText("Book not found.");
            }

        } catch (Exception ex) {
            lblMessage.setText("Error searching book.");
        }
    }

    private void updateBook() {

        String serial = txtSerial.getText().trim();
        String name = txtName.getText().trim();
        String author = txtAuthor.getText().trim();
        String category = txtCategory.getText().trim();
        String costText = txtCost.getText().trim();
        String status = cmbStatus.getSelectedItem().toString();

        if (serial.isEmpty() || name.isEmpty() || author.isEmpty()
                || category.isEmpty() || costText.isEmpty()) {

            lblMessage.setText("All fields are mandatory.");
            return;
        }

        try {

            double cost = Double.parseDouble(costText);

            Connection con = DBConnection.getConnection();
            String sql = "UPDATE books SET name=?, author=?, category=?, cost=?, status=? WHERE serial_no=?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, name);
            pst.setString(2, author);
            pst.setString(3, category);
            pst.setDouble(4, cost);
            pst.setString(5, status);
            pst.setString(6, serial);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                lblMessage.setForeground(Color.GREEN);
                lblMessage.setText("Book updated successfully.");
            } else {
                lblMessage.setForeground(Color.RED);
                lblMessage.setText("Book not found.");
            }

        } catch (NumberFormatException ex) {
            lblMessage.setText("Cost must be numeric.");
        } catch (Exception ex) {
            lblMessage.setText("Error updating book.");
        }
    }
}
