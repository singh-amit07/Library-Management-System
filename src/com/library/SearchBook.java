package com.library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SearchBook extends JFrame implements ActionListener {

JTextField searchField;
JButton searchButton, issueButton, backButton;
JTable table;
DefaultTableModel model;

SearchBook() {

setTitle("Search Book");
setLayout(null);

JLabel searchLabel = new JLabel("Search Title:");
searchLabel.setBounds(50, 20, 100, 30);
add(searchLabel);

searchField = new JTextField();
searchField.setBounds(150, 20, 200, 30);
add(searchField);

searchButton = new JButton("Search");
searchButton.setBounds(370, 20, 100, 30);
searchButton.addActionListener(this);
add(searchButton);

model = new DefaultTableModel(
new Object[]{"Select", "Book ID", "Title", "Author", "Available"}, 0) {

public Class<?> getColumnClass(int column) {
if (column == 0) return Boolean.class;
return String.class;
}
};

table = new JTable(model);

JScrollPane sp = new JScrollPane(table);
sp.setBounds(50, 70, 600, 200);
add(sp);

issueButton = new JButton("Issue Selected");
issueButton.setBounds(150, 300, 150, 30);
issueButton.addActionListener(this);
add(issueButton);

backButton = new JButton("Back");
backButton.setBounds(350, 300, 150, 30);
backButton.addActionListener(this);
add(backButton);

setSize(720, 400);
setLocation(300, 200);
setVisible(true);
}

public void actionPerformed(ActionEvent ae) {


if (ae.getSource() == searchButton) {

model.setRowCount(0);

try {

Conn c = new Conn();

String query = "SELECT book_id, title, author, available_quantity FROM books " +
"WHERE title LIKE '%" + searchField.getText() + "%' " +
"AND available_quantity > 0";

ResultSet rs = c.s.executeQuery(query);

while (rs.next()) {

model.addRow(new Object[]{
false,
rs.getString("book_id"),
rs.getString("title"),
rs.getString("author"),
rs.getString("available_quantity")
});
}

} catch (Exception e) {
JOptionPane.showMessageDialog(null,
"Search Failed!");
}
}


if (ae.getSource() == issueButton) {

int selectedRow = -1;

for (int i = 0; i < model.getRowCount(); i++) {
Boolean checked = (Boolean) model.getValueAt(i, 0);
if (checked != null && checked) {
selectedRow = i;
break;
}
}

if (selectedRow == -1) {
JOptionPane.showMessageDialog(null,
"Please select one book to issue!");
return;
}

int bookId = Integer.parseInt(
model.getValueAt(selectedRow, 1).toString());

String memberIdStr = JOptionPane.showInputDialog(
"Enter Member ID:");

if (memberIdStr == null || memberIdStr.isEmpty()) {
JOptionPane.showMessageDialog(null,
"Member ID required!");
return;
}


int memberId;

try {
memberId = Integer.parseInt(memberIdStr);
} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(null,
"Member ID must be numeric!");
return;
}

try {

Conn c = new Conn();


ResultSet memberCheck = c.s.executeQuery(
"SELECT expiry_date, status FROM members WHERE member_id=" + memberId);

if (memberCheck.next()) {

String status = memberCheck.getString("status");
java.sql.Date expiryDate = memberCheck.getDate("expiry_date");
java.sql.Date today = new java.sql.Date(System.currentTimeMillis());

if (!status.equals("Active")) {
JOptionPane.showMessageDialog(null,
"Membership is not active!");
return;
}

if (expiryDate.before(today)) {
JOptionPane.showMessageDialog(null,
"Membership expired!");
return;
}

} else {
JOptionPane.showMessageDialog(null,
"Invalid Member ID!");
return;
}


ResultSet duplicateCheck = c.s.executeQuery(
"SELECT * FROM issue_book WHERE member_id=" + memberId +
" AND book_id=" + bookId + " AND status='Issued'");

if (duplicateCheck.next()) {
JOptionPane.showMessageDialog(null,
"This member already has this book issued!");
return;
}


ResultSet rs = c.s.executeQuery(
"SELECT available_quantity FROM books WHERE book_id=" + bookId);

if (rs.next()) {

int available = rs.getInt("available_quantity");

if (available <= 0) {
JOptionPane.showMessageDialog(null,
"Book not available!");
return;
}


PreparedStatement pst = c.c.prepareStatement(
"INSERT INTO issue_book (member_id, book_id, issue_date, due_date, status) " +
"VALUES (?, ?, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 15 DAY), 'Issued')");

pst.setInt(1, memberId);
pst.setInt(2, bookId);

pst.executeUpdate();



String updateQuery =
"UPDATE books SET available_quantity = available_quantity - 1 " +
"WHERE book_id=" + bookId;

c.s.executeUpdate(updateQuery);

JOptionPane.showMessageDialog(null,
"Book Issued Successfully!");

model.removeRow(selectedRow);

}

} catch (Exception e) {
JOptionPane.showMessageDialog(null,
"Issue Failed!");
}
}

if (ae.getSource() == backButton) {
setVisible(false);
new UserHome();
}
}
}