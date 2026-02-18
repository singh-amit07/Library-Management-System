package com.library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReturnBook extends JFrame implements ActionListener {

JTextField issueField;
JButton returnButton, backButton;

ReturnBook() {

setTitle("Return Book");
setLayout(null);

JLabel heading = new JLabel("Return Book");
heading.setBounds(130, 20, 200, 30);
heading.setFont(new Font("Arial", Font.BOLD, 22));
add(heading);

JLabel issueLabel = new JLabel("Issue ID:");
issueLabel.setBounds(50, 100, 100, 30);
add(issueLabel);

issueField = new JTextField();
issueField.setBounds(150, 100, 150, 30);
add(issueField);

returnButton = new JButton("Return");
returnButton.setBounds(80, 180, 100, 30);
returnButton.addActionListener(this);
add(returnButton);

backButton = new JButton("Back");
backButton.setBounds(200, 180, 100, 30);
backButton.addActionListener(this);
add(backButton);

setSize(400, 300);
setLocation(500, 200);
setVisible(true);
}

public void actionPerformed(ActionEvent ae) {

if (ae.getSource() == returnButton) {

int issueId;

try {
issueId = Integer.parseInt(issueField.getText());
} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(null,
"Issue ID must be numeric!");
return;
}


try {

Conn c = new Conn();


ResultSet rs = c.s.executeQuery(
"SELECT book_id, due_date FROM issue_book WHERE issue_id = " + issueId + " AND status = 'Issued'");

if (rs.next()) {

int bookId = rs.getInt("book_id");
LocalDate dueDate = rs.getDate("due_date").toLocalDate();
LocalDate returnDate = LocalDate.now();

long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
double fine = 0;

if (daysLate > 0) {
fine = daysLate * 10;   // ₹10 per day
}

setVisible(false);
new PayFine(issueId, bookId, fine);


} else {

JOptionPane.showMessageDialog(null,
"Invalid Issue ID or Already Returned!");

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