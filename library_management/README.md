OVERVIEW - 

This is a role-based Library Management System developed using Java Swing for the frontend and MySQL for the backend.

The system supports two types of users:

Admin

User (Member)

It implements a complete workflow including membership creation, user account management, book request approval, issue/return system, fine calculation, and reporting.

FEATURES - 
    Authenticcation - 
        Role-based login (ADMIN / USER)
        Secure membership linking
        Separate dashboard for Admin and User

    Admin Functionalities - 
        Maintenance 
            Add Membership
            Add User (linked to membership)
            Update Membership
            Update Book/Movie
            Add Book/Movie
        Transactions
            Check Book Availability
            Approve / Reject Book Requests
            Issue Book
            Return Book
            Fine Calculation
            Fine Payment
        Reports
            All Books & Movies
            All Members
            Issued Books
            Overdue Books
            Pending Issue Requests
    User Functionalities - 
        View All Books & Movies
        Check Book Availability (Search by Name)
        Request Book
        Return Book
        View My Issued Books
        View My Requests
        Logout

Database Design - 
    Tables Used - 
        users
        memberships
        books
        issues
    Key Relationships -
        users.membership_id → memberships.membership_id
        issues.membership_id → memberships.membership_id
        issues.serial_no → books.serial_no

System Workflow - 
    Membership & User Creation - 
        Admin creates Membership → membership_id auto-generated.
        Admin creates User → selects membership from dropdown.
        User logs in using assigned username & password.
    Book Request & Approval Flow - 
        User requests a book → status = PENDING
        Admin approves - 
            issue_date set
            return_date = issue_date + 15 days
            status = ISSUED
        On return - 
            Fine calculated (₹5 per extra day after 15 days)
            status = RETURNED

Technologies Used - 
    Java (JDK 8+)
    Java Swing (GUI)
    MySQL
    JDBC (MySQL Connector J)

Setup Instructions - 
    Create Database - 
        CREATE DATABASE library_db;
        USE library_db;
    Run Table Creation Scripts - 
        Create tables for users, memberships, books, issues
    Configure DB Connection - 
        Update DB credentials in - 
            util/DBConnection.java

            private static final String URL = "jdbc:mysql://localhost:3306/library_db";
            private static final String USER = "root";
            private static final String PASSWORD = "your_password";
    Add MySQL Connector JAR - 
        Add MySQL connector to project libraries.
    Run Application - 
        LoginFrame.java

Assumptions - 
    Admin is responsible for creating memberships and user accounts.
    Each user corresponds to exactly one membership.
    Fine is calculated automatically during book return.
    Passwords are stored as plain text (can be upgraded to hashed version if required).

Design Decisions - 
    Role-based authentication implemented using ENUM in users table.
    Membership and login credentials are linked via membership_id.
    Approval workflow implemented using status field in issues.
    Foreign keys used to ensure data consistency.
    UI kept simple and functional for clarity.
