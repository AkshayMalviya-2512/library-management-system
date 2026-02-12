package ui;

import util.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

public class AddBookFrame extends JFrame{
    private JTextField txtSerial, txtName, txtAuthor, txtCategory, txtCost;
    private JRadioButton rbBook, rbMovie;
    private JButton btnSave;
    private JLabel lblMessage;


    public AddBookFrame() {
        setTitle("Add Book");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents(){
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Add Book / Movie", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(9, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        rbBook = new JRadioButton("Book", true); // default
        rbMovie = new JRadioButton("Movie");

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbBook);
        bg.add(rbMovie);

        JPanel radioPanel = new JPanel();
        radioPanel.add(rbBook);
        radioPanel.add(rbMovie);

        txtSerial = new JTextField();
        txtName = new JTextField();
        txtAuthor = new JTextField();
        txtCategory = new JTextField();
        txtCost = new JTextField();

        btnSave = new JButton("Save");
        lblMessage = new JLabel("");
        lblMessage.setForeground(Color.RED);

        panel.add(new JLabel("Type *"));
        panel.add(radioPanel);

        panel.add(new JLabel("Serial Number *"));
        panel.add(txtSerial);

        panel.add(new JLabel("Name *"));
        panel.add(txtName);

        panel.add(new JLabel("Author *"));
        panel.add(txtAuthor);

        panel.add(new JLabel("Category *"));
        panel.add(txtCategory);

        panel.add(new JLabel("Cost *"));
        panel.add(txtCost);

        panel.add(new JLabel("Procurement Date"));
        panel.add(new JLabel(LocalDate.now().toString()));

        panel.add(new JLabel(""));
        panel.add(btnSave);

        panel.add(new JLabel(""));
        panel.add(lblMessage);

        add(panel, BorderLayout.CENTER);

        btnSave.addActionListener(e -> saveBook());
    }

    private void saveBook() {

        String type = rbBook.isSelected() ? "Book" : "Movie";
        String serial = txtSerial.getText().trim();
        String name = txtName.getText().trim();
        String author = txtAuthor.getText().trim();
        String category = txtCategory.getText().trim();
        String costText = txtCost.getText().trim();

        if (serial.isEmpty() || name.isEmpty() || author.isEmpty()
                || category.isEmpty() || costText.isEmpty()) {

            lblMessage.setText("All fields are mandatory.");
            return;
        }

        try {

            double cost = Double.parseDouble(costText);
            LocalDate today = LocalDate.now();

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO books (serial_no, name, author, category, cost, procurement_date, status) VALUES (?, ?, ?, ?, ?, ?, 'AVAILABLE')";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, serial);
            pst.setString(2, name);
            pst.setString(3, author);
            pst.setString(4, category);
            pst.setDouble(5, cost);
            pst.setDate(6, java.sql.Date.valueOf(today));

            pst.executeUpdate();

            lblMessage.setForeground(Color.GREEN);
            lblMessage.setText(type + " added successfully!");

            clearFields();

        } catch (NumberFormatException ex) {
            lblMessage.setText("Cost must be numeric.");
        } catch (Exception ex) {
            lblMessage.setText("Error: Serial number might already exist.");
        }
    }

    private void clearFields() {
        txtSerial.setText("");
        txtName.setText("");
        txtAuthor.setText("");
        txtCategory.setText("");
        txtCost.setText("");
        rbBook.setSelected(true);
    }
}
