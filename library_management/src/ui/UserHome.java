package ui;

import javax.swing.*;
import java.awt.*;

public class UserHome extends JFrame {

    private int membershipId;

    public UserHome(int membershipId) {
        this.membershipId = membershipId;

        setTitle("User Home - Library Management System");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel("User Dashboard", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(7, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));

        JButton btnViewBooks = new JButton("View All Books & Movies");
        JButton btnCheckAvailability = new JButton("Check Book Availability");
        JButton btnRequestBook = new JButton("Request Book");
        JButton btnReturnBook = new JButton("Return Book");
        JButton btnMyIssued = new JButton("My Issued Books");
        JButton btnMyRequests = new JButton("My Pending Requests");
        JButton btnLogout = new JButton("Logout");

        panel.add(btnViewBooks);
        panel.add(btnCheckAvailability);
        panel.add(btnRequestBook);
        panel.add(btnReturnBook);
        panel.add(btnMyIssued);
        panel.add(btnMyRequests);
        panel.add(btnLogout);

        add(panel, BorderLayout.CENTER);

        //  Button Connections

        btnViewBooks.addActionListener(e ->
                new AllBooksReportFrame().setVisible(true)
        );

        btnCheckAvailability.addActionListener(e ->
                new CheckAvailabilityFrame().setVisible(true)
        );

        btnRequestBook.addActionListener(e ->
                new IssueBook().setVisible(true)
        );

        btnReturnBook.addActionListener(e ->
                new ReturnBook().setVisible(true)
        );

        btnMyIssued.addActionListener(e ->
                new MyIssuedBooksFrame(membershipId).setVisible(true)
        );

        btnMyRequests.addActionListener(e ->
                new MyRequestsFrame(membershipId).setVisible(true)
        );

        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }
}
