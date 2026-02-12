package ui;

import javax.swing.*;
import java.awt.*;

public class MaintenanceFrame extends JFrame{
    private JButton btnAddMembership, btnUpdateMembership;
    private JButton btnAddBook, btnUpdateBook;
    private JButton btnAddUser, btnUpdateUser;
    private JButton btnClose;

    public MaintenanceFrame() {

        setTitle("Maintenance Module");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        initComponents();
    }

    private void initComponents(){

        JLabel title = new JLabel("Maintenance Menu", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));

        btnAddMembership = new JButton("Add Membership");
        btnUpdateMembership = new JButton("Update Membership");
        btnAddBook = new JButton("Add Book / Movie");
        btnUpdateBook = new JButton("Update Book / Movie");
        btnAddUser = new JButton("Add User");
        btnUpdateUser = new JButton("Update User");
        btnClose = new JButton("Close");

        panel.add(btnAddMembership);
        panel.add(btnUpdateMembership);
        panel.add(btnAddBook);
        panel.add(btnUpdateBook);
        panel.add(btnAddUser);
        panel.add(btnUpdateUser);
        panel.add(btnClose);

        add(panel, BorderLayout.CENTER);

        // Actions
        btnAddMembership.addActionListener(e -> new AddMembershipFrame().setVisible(true));
        btnUpdateMembership.addActionListener(e -> new UpdateMembershipFrame().setVisible(true));
        btnAddBook.addActionListener(e -> new AddBookFrame().setVisible(true));
        btnUpdateBook.addActionListener(e -> new UpdateBookFrame().setVisible(true));
        btnAddUser.addActionListener(e -> new AddUserFrame().setVisible(true));
        btnUpdateUser.addActionListener(e -> new UpdateUserFrame().setVisible(true));

        btnClose.addActionListener(e -> dispose());
    }
}
