package com.library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminHome extends JFrame implements ActionListener {

JButton addBook, viewBooks, issueBook, returnBook, logout,
updateBook, addMembership, updateMembership, activeIssues,overdueReturns;




AdminHome() {

setTitle("Library Management - Admin Dashboard");
setLayout(null);

JLabel heading = new JLabel("Admin Dashboard");
heading.setBounds(130, 20, 300, 30);
heading.setFont(new Font("Arial", Font.BOLD, 22));
add(heading);

addBook = new JButton("Add Book");
addBook.setBounds(100, 80, 200, 30);
addBook.addActionListener(this);
add(addBook);

viewBooks = new JButton("View Books");
viewBooks.setBounds(100, 130, 200, 30);
viewBooks.addActionListener(this);
add(viewBooks);

issueBook = new JButton("Issue Book");
issueBook.setBounds(100, 180, 200, 30);
issueBook.addActionListener(this);
add(issueBook);

returnBook = new JButton("Return Book");
returnBook.setBounds(100, 230, 200, 30);
returnBook.addActionListener(this);
add(returnBook);

logout = new JButton("Logout");
logout.setBounds(100, 280, 200, 30);
logout.addActionListener(this);
add(logout);

updateBook = new JButton("Update Book");
updateBook.setBounds(100, 330, 200, 30);
updateBook.addActionListener(this);
add(updateBook);

addMembership = new JButton("Add Membership");
addMembership.setBounds(100, 380, 200, 30);
addMembership.addActionListener(this);
add(addMembership);

updateMembership = new JButton("Update Membership");
updateMembership.setBounds(100, 430, 200, 30);
updateMembership.addActionListener(this);
add(updateMembership);

activeIssues = new JButton("Active Issues");
activeIssues.setBounds(100, 480, 200, 30);
activeIssues.addActionListener(this);
add(activeIssues);

overdueReturns = new JButton("Overdue Returns");
overdueReturns.setBounds(100, 530, 200, 30);
overdueReturns.addActionListener(this);
add(overdueReturns);






setSize(400, 400);
setLocation(500, 200);
setVisible(true);
}

public void actionPerformed(ActionEvent ae) {

if (ae.getSource() == logout) {
setVisible(false);
new AdminLogin();
}

if (ae.getSource() == addBook) {
setVisible(false);
new AddBook();
}

if (ae.getSource() == viewBooks) {
setVisible(false);
new ViewBooks();
}


if (ae.getSource() == issueBook) {
setVisible(false);
new IssueBook();
}



if (ae.getSource() == returnBook) {
setVisible(false);
new ReturnBook();
}


if (ae.getSource() == updateBook) {
setVisible(false);
new UpdateBook();
}

if (ae.getSource() == addMembership) {
setVisible(false);
new AddMembership();
}

if (ae.getSource() == updateMembership) {
setVisible(false);
new UpdateMembership();
}

if (ae.getSource() == activeIssues) {
setVisible(false);
new ActiveIssues();
}

if (ae.getSource() == overdueReturns) {
setVisible(false);
new OverdueReturns();
}







}
}