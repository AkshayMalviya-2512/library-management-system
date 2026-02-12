package ui;

import javax.swing.*;
import java.awt.*;

public class ReportsFrame extends JFrame {

    private JButton btnAllBooks;
    private JButton btnAllMembers;
    private JButton btnIssuedBooks;
    private JButton btnOverdueBooks;
    private JButton btnBack;
    private JButton btnPendingRequests;
    private JButton btnApproveRequests;
    private String role;



    public ReportsFrame(String role) {
        this.role=role;

        setTitle("Reports");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel("Reports Menu", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(7, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

        btnAllBooks = new JButton("All Books and movies");
        btnAllMembers = new JButton("All Members");
        btnIssuedBooks = new JButton("Issued Books");
        btnOverdueBooks = new JButton("Overdue Books");
        btnPendingRequests = new JButton("Pending Issue Requests");
        btnApproveRequests = new JButton("Approve / Reject Requests");
        btnBack = new JButton("Back");

        panel.add(btnAllBooks);
        panel.add(btnAllMembers);
        panel.add(btnIssuedBooks);
        panel.add(btnOverdueBooks);
        panel.add(btnPendingRequests);
        panel.add(btnApproveRequests);
        panel.add(btnBack);

        add(panel, BorderLayout.CENTER);

        // ROLE BASED VISIBILITY LOGIC
        if (!role.equalsIgnoreCase("ADMIN")) {

            // Hide everything except All Books and Movies
            btnAllMembers.setVisible(false);
            btnIssuedBooks.setVisible(false);
            btnOverdueBooks.setVisible(false);
            btnPendingRequests.setVisible(false);
            btnApproveRequests.setVisible(false);
        }

        // Connections
        btnAllBooks.addActionListener(e ->
                new AllBooksReportFrame().setVisible(true)
        );

        btnAllMembers.addActionListener(e ->
                new AllMembersReportFrame().setVisible(true)
        );

        btnIssuedBooks.addActionListener(e ->
                new IssuedBooksReportFrame().setVisible(true)
        );

        btnOverdueBooks.addActionListener(e ->
                new OverdueBooksReportFrame().setVisible(true)
        );
        btnPendingRequests.addActionListener(e ->
            new PendingRequestsReportFrame().setVisible(true)
        );
        btnApproveRequests.addActionListener(e ->
            new ApproveRequestFrame().setVisible(true)
        );


        btnBack.addActionListener(e -> dispose());
    }
}
