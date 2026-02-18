package com.library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateBook extends JFrame implements ActionListener {

JTextField serialField, titleField, authorField, categoryField, quantityField;
JRadioButton bookRadio, movieRadio;
ButtonGroup typeGroup;
JButton searchButton, updateButton, backButton;

UpdateBook() {

setTitle("Update Book / Movie");
setLayout(null);

JLabel heading = new JLabel("Update Book / Movie");
heading.setBounds(100, 20, 250, 30);
heading.setFont(new Font("Arial", Font.BOLD, 20));
add(heading);

JLabel serial = new JLabel("Serial No:");
serial.setBounds(50, 70, 100, 30);
add(serial);

serialField = new JTextField();
serialField.setBounds(150, 70, 150, 30);
add(serialField);

searchButton = new JButton("Search");
searchButton.setBounds(310, 70, 80, 30);
searchButton.addActionListener(this);
add(searchButton);

bookRadio = new JRadioButton("Book");
movieRadio = new JRadioButton("Movie");

bookRadio.setBounds(120, 110, 80, 30);
movieRadio.setBounds(220, 110, 80, 30);

typeGroup = new ButtonGroup();
typeGroup.add(bookRadio);
typeGroup.add(movieRadio);

add(bookRadio);
add(movieRadio);

JLabel title = new JLabel("Title:");
title.setBounds(50, 150, 100, 30);
add(title);

titleField = new JTextField();
titleField.setBounds(150, 150, 180, 30);
add(titleField);

JLabel author = new JLabel("Author:");
author.setBounds(50, 200, 100, 30);
add(author);

authorField = new JTextField();
authorField.setBounds(150, 200, 180, 30);
add(authorField);

JLabel category = new JLabel("Category:");
category.setBounds(50, 250, 100, 30);
add(category);

categoryField = new JTextField();
categoryField.setBounds(150, 250, 180, 30);
add(categoryField);

JLabel quantity = new JLabel("Quantity:");
quantity.setBounds(50, 300, 100, 30);
add(quantity);

quantityField = new JTextField();
quantityField.setBounds(150, 300, 180, 30);
add(quantityField);

updateButton = new JButton("Update");
updateButton.setBounds(80, 360, 120, 30);
updateButton.addActionListener(this);
add(updateButton);

backButton = new JButton("Back");
backButton.setBounds(220, 360, 120, 30);
backButton.addActionListener(this);
add(backButton);

setSize(450, 450);
setLocation(500, 150);
setVisible(true);
}

public void actionPerformed(ActionEvent ae) {

if (ae.getSource() == searchButton) {

if (serialField.getText().isEmpty()) {
JOptionPane.showMessageDialog(null, "Enter Serial No!");
return;
}

try {

Conn c = new Conn();

String query = "SELECT * FROM books WHERE serial_no = '" +
serialField.getText() + "'";

ResultSet rs = c.s.executeQuery(query);

if (rs.next()) {

titleField.setText(rs.getString("title"));
authorField.setText(rs.getString("author"));
categoryField.setText(rs.getString("category"));
quantityField.setText(rs.getString("quantity"));

String type = rs.getString("book_type");

if (type.equals("Book")) {
bookRadio.setSelected(true);
} else {
movieRadio.setSelected(true);
}

} else {
JOptionPane.showMessageDialog(null,
"Book not found!");
}

} catch (Exception e) {
e.printStackTrace();
}
}

if (ae.getSource() == updateButton) {

if (serialField.getText().isEmpty() ||
titleField.getText().isEmpty() ||
authorField.getText().isEmpty() ||
categoryField.getText().isEmpty() ||
quantityField.getText().isEmpty()) {

JOptionPane.showMessageDialog(null,
"All fields mandatory!");
return;
}

try {

String type = bookRadio.isSelected() ? "Book" : "Movie";

Conn c = new Conn();

String query = "UPDATE books SET title='" + titleField.getText() +
"', author='" + authorField.getText() +
"', category='" + categoryField.getText() +
"', quantity=" + quantityField.getText() +
", book_type='" + type +
"' WHERE serial_no='" + serialField.getText() + "'";

c.s.executeUpdate(query);

JOptionPane.showMessageDialog(null,
"Book Updated Successfully!");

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