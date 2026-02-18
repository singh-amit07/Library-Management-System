package com.library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PayFine extends JFrame implements ActionListener {

int issueId;
int bookId;
double fine;

JTextField issueField, fineField;
JCheckBox finePaid;
JTextArea remarksArea;
JButton confirmButton, cancelButton;

PayFine(int issueId, int bookId, double fine) {

this.issueId = issueId;
this.bookId = bookId;
this.fine = fine;

setTitle("Pay Fine");
setLayout(null);

JLabel heading = new JLabel("Fine Payment");
heading.setBounds(130, 20, 200, 30);
heading.setFont(new Font("Arial", Font.BOLD, 20));
add(heading);

JLabel issueLabel = new JLabel("Issue ID:");
issueLabel.setBounds(50, 80, 100, 30);
add(issueLabel);

issueField = new JTextField(String.valueOf(issueId));
issueField.setBounds(150, 80, 180, 30);
issueField.setEditable(false);
add(issueField);

JLabel fineLabel = new JLabel("Fine Amount:");
fineLabel.setBounds(50, 130, 100, 30);
add(fineLabel);

fineField = new JTextField(String.valueOf(fine));
fineField.setBounds(150, 130, 180, 30);
fineField.setEditable(false);
add(fineField);

finePaid = new JCheckBox("Fine Paid");
finePaid.setBounds(150, 170, 150, 30);
add(finePaid);

JLabel remarks = new JLabel("Remarks:");
remarks.setBounds(50, 210, 100, 30);
add(remarks);

remarksArea = new JTextArea();
remarksArea.setBounds(150, 210, 180, 60);
add(remarksArea);

confirmButton = new JButton("Confirm");
confirmButton.setBounds(80, 300, 120, 30);
confirmButton.addActionListener(this);
add(confirmButton);

cancelButton = new JButton("Cancel");
cancelButton.setBounds(220, 300, 120, 30);
cancelButton.addActionListener(this);
add(cancelButton);

setSize(420, 400);
setLocation(500, 200);
setVisible(true);
}

public void actionPerformed(ActionEvent ae) {

if (ae.getSource() == confirmButton) {

if (fine > 0 && !finePaid.isSelected()) {

JOptionPane.showMessageDialog(null,
"Fine must be paid before completing return!");
return;
}

try {

Conn c = new Conn();


PreparedStatement pstReturn = c.c.prepareStatement(
"INSERT INTO return_book (issue_id, return_date, fine_amount) " +
"VALUES (?, CURDATE(), ?)");

pstReturn.setInt(1, issueId);
pstReturn.setDouble(2, fine);
pstReturn.executeUpdate();


PreparedStatement pstBook = c.c.prepareStatement(
"UPDATE books SET available_quantity = available_quantity + 1 " +
"WHERE book_id = ?");

pstBook.setInt(1, bookId);
pstBook.executeUpdate();


PreparedStatement pstIssue = c.c.prepareStatement(
"UPDATE issue_book SET status = ?, fine_paid = ? WHERE issue_id = ?");

pstIssue.setString(1, "Returned");
pstIssue.setBoolean(2, finePaid.isSelected());
pstIssue.setInt(3, issueId);
pstIssue.executeUpdate();

JOptionPane.showMessageDialog(null,
"Return Completed Successfully!");

setVisible(false);
new AdminHome();

} catch (Exception e) {

JOptionPane.showMessageDialog(null,
"Return Process Failed!");
}
}

if (ae.getSource() == cancelButton) {
setVisible(false);
new AdminHome();
}
}

}