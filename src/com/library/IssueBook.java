package com.library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;

public class IssueBook extends JFrame implements ActionListener {

JTextField memberField, bookField;
JButton issueButton, backButton;

IssueBook() {

setTitle("Issue Book");
setLayout(null);

JLabel heading = new JLabel("Issue Book");
heading.setBounds(140, 20, 200, 30);
heading.setFont(new Font("Arial", Font.BOLD, 22));
add(heading);

JLabel memberLabel = new JLabel("Member ID:");
memberLabel.setBounds(50, 100, 100, 30);
add(memberLabel);

memberField = new JTextField();
memberField.setBounds(150, 100, 150, 30);
add(memberField);

JLabel bookLabel = new JLabel("Book ID:");
bookLabel.setBounds(50, 150, 100, 30);
add(bookLabel);

bookField = new JTextField();
bookField.setBounds(150, 150, 150, 30);
add(bookField);

issueButton = new JButton("Issue");
issueButton.setBounds(80, 220, 100, 30);
issueButton.addActionListener(this);
add(issueButton);

backButton = new JButton("Back");
backButton.setBounds(200, 220, 100, 30);
backButton.addActionListener(this);
add(backButton);

setSize(400, 350);
setLocation(500, 200);
setVisible(true);
}

public void actionPerformed(ActionEvent ae) {

if (ae.getSource() == issueButton) {

int memberId = Integer.parseInt(memberField.getText());
int bookId = Integer.parseInt(bookField.getText());

try {

Conn c = new Conn();


ResultSet rs = c.s.executeQuery(
"SELECT available_quantity FROM books WHERE book_id = " + bookId);

if (rs.next()) {

int available = rs.getInt("available_quantity");

if (available > 0) {

LocalDate issueDate = LocalDate.now();
LocalDate dueDate = issueDate.plusDays(7);


String insertQuery =
"INSERT INTO issue_book (member_id, book_id, issue_date, due_date, status) VALUES (" +
memberId + "," + bookId + ",'" + issueDate + "','" + dueDate + "','Issued')";

c.s.executeUpdate(insertQuery);


String updateQuery =
"UPDATE books SET available_quantity = available_quantity - 1 WHERE book_id = " + bookId;

c.s.executeUpdate(updateQuery);

JOptionPane.showMessageDialog(null, "Book Issued Successfully!");

} else {

JOptionPane.showMessageDialog(null, "Book Not Available!");

}

} else {

JOptionPane.showMessageDialog(null, "Invalid Book ID!");

}

} catch (Exception e) {
e.printStackTrace();
}
}

if (ae.getSource() == backButton) {
setVisible(false);
new AdminHome();
}
}
}