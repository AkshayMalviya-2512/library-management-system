package ui;

import javax.swing.*;
import java.awt.*;

public class TransactionsMenuFrame extends JFrame {

    private JButton btnCheckAvailability;
    private JButton btnIssueBook;
    private JButton btnReturnBook;
    private JButton btnBack;
    private JButton btnFinePayment;

    public TransactionsMenuFrame() {

        setTitle("Transactions");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel("Transactions Menu", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        btnCheckAvailability = new JButton("Check Availability");
        btnIssueBook = new JButton("Issue Book");
        btnReturnBook = new JButton("Return Book");
        btnBack = new JButton("Back");
        btnFinePayment = new JButton("Fine Payment");

        panel.add(btnCheckAvailability);
        panel.add(btnIssueBook);
        panel.add(btnReturnBook);
        panel.add(btnBack);
        panel.add(btnFinePayment);

        add(panel, BorderLayout.CENTER);

        //  Connect buttons
        btnCheckAvailability.addActionListener(e ->
                new CheckAvailabilityFrame().setVisible(true)
        );

        btnIssueBook.addActionListener(e ->
                new IssueBook().setVisible(true)
        );

        btnReturnBook.addActionListener(e ->
                new ReturnBook().setVisible(true)
        );

        btnFinePayment.addActionListener(e ->
            new FinePaymentFrame().setVisible(true)
        );

        btnBack.addActionListener(e -> dispose());
    }
}
