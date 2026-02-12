package ui;

import util.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

public class AddMembershipFrame extends JFrame {
    private JTextField txtFirstName, txtLastName, txtContact, txtAddress, txtAadhar;
    private JRadioButton rb6Months, rb1Year, rb2Years;
    private JButton btnSave;
    private JLabel lblMessage;

    public AddMembershipFrame() {
        setTitle("Add Membership");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel("Add Membership", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(10, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        txtFirstName = new JTextField();
        txtLastName = new JTextField();
        txtContact = new JTextField();
        txtAddress = new JTextField();
        txtAadhar = new JTextField();

        rb6Months = new JRadioButton("6 Months", true); // default selected
        rb1Year = new JRadioButton("1 Year");
        rb2Years = new JRadioButton("2 Years");

        ButtonGroup bg = new ButtonGroup();
        bg.add(rb6Months);
        bg.add(rb1Year);
        bg.add(rb2Years);

        btnSave = new JButton("Save");
        lblMessage = new JLabel("");
        lblMessage.setForeground(Color.RED);

        panel.add(new JLabel("First Name *"));
        panel.add(txtFirstName);

        panel.add(new JLabel("Last Name *"));
        panel.add(txtLastName);

        panel.add(new JLabel("Contact Number *"));
        panel.add(txtContact);

        panel.add(new JLabel("Address *"));
        panel.add(txtAddress);

        panel.add(new JLabel("Aadhar No *"));
        panel.add(txtAadhar);

        panel.add(new JLabel("Membership Duration *"));

        JPanel radioPanel = new JPanel();
        radioPanel.add(rb6Months);
        radioPanel.add(rb1Year);
        radioPanel.add(rb2Years);
        panel.add(radioPanel);

        panel.add(new JLabel(""));
        panel.add(btnSave);

        panel.add(new JLabel(""));
        panel.add(lblMessage);

        add(panel, BorderLayout.CENTER);

        btnSave.addActionListener(e -> saveMembership());
    }

    private void saveMembership(){
        String firstName = txtFirstName.getText().trim();
        String lastName = txtLastName.getText().trim();
        String contact = txtContact.getText().trim();
        String address = txtAddress.getText().trim();
        String aadhar = txtAadhar.getText().trim();

        if (firstName.isEmpty() || lastName.isEmpty() || contact.isEmpty()
                || address.isEmpty() || aadhar.isEmpty()) {

            lblMessage.setText("All fields are mandatory.");
            return;
        }

        LocalDate startDate = LocalDate.now();
        LocalDate endDate;

        if (rb6Months.isSelected()) {
            endDate = startDate.plusMonths(6);
        } else if (rb1Year.isSelected()) {
            endDate = startDate.plusYears(1);
        } else {
            endDate = startDate.plusYears(2);
        }

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO memberships (first_name, last_name, contact_number, address, aadhar_no, start_date, end_date, status) VALUES (?, ?, ?, ?, ?, ?, ?, 'ACTIVE')";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, firstName);
            pst.setString(2, lastName);
            pst.setString(3, contact);
            pst.setString(4, address);
            pst.setString(5, aadhar);
            pst.setDate(6, java.sql.Date.valueOf(startDate));
            pst.setDate(7, java.sql.Date.valueOf(endDate));

            pst.executeUpdate();

            lblMessage.setForeground(Color.GREEN);
            lblMessage.setText("Membership added successfully!");

            clearFields();

        } catch (Exception ex) {
            ex.printStackTrace();
            lblMessage.setText("Error saving membership.");
        }
    }

    private void clearFields() {
        txtFirstName.setText("");
        txtLastName.setText("");
        txtContact.setText("");
        txtAddress.setText("");
        txtAadhar.setText("");
        rb6Months.setSelected(true);
    }
}
