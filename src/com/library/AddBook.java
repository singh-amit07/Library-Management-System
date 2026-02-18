package com.library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddBook extends JFrame implements ActionListener {

JTextField titleField, authorField, categoryField, quantityField, serialField;
JRadioButton bookRadio, movieRadio;
ButtonGroup typeGroup;
JButton addButton, backButton;

AddBook() {

setTitle("Add Book / Movie");
setLayout(null);

JLabel heading = new JLabel("Add Book / Movie");
heading.setBounds(120, 20, 250, 30);
heading.setFont(new Font("Arial", Font.BOLD, 20));
add(heading);


bookRadio = new JRadioButton("Book");
bookRadio.setBounds(120, 60, 80, 30);
bookRadio.setSelected(true); // Default = Book

movieRadio = new JRadioButton("Movie");
movieRadio.setBounds(220, 60, 80, 30);

typeGroup = new ButtonGroup();
typeGroup.add(bookRadio);
typeGroup.add(movieRadio);

add(bookRadio);
add(movieRadio);

JLabel serial = new JLabel("Serial No:");
serial.setBounds(50, 100, 100, 30);
add(serial);

serialField = new JTextField();
serialField.setBounds(150, 100, 180, 30);
add(serialField);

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

addButton = new JButton("Add");
addButton.setBounds(80, 360, 120, 30);
addButton.addActionListener(this);
add(addButton);

backButton = new JButton("Back");
backButton.setBounds(220, 360, 120, 30);
backButton.addActionListener(this);
add(backButton);

setSize(420, 450);
setLocation(500, 150);
setVisible(true);
}

public void actionPerformed(ActionEvent ae) {

if (ae.getSource() == addButton) {


if (serialField.getText().isEmpty() ||
titleField.getText().isEmpty() ||
authorField.getText().isEmpty() ||
categoryField.getText().isEmpty() ||
quantityField.getText().isEmpty()) {

JOptionPane.showMessageDialog(null,
"All fields are mandatory!");
return;
}

String type = bookRadio.isSelected() ? "Book" : "Movie";
String serial = serialField.getText();
String title = titleField.getText();
String author = authorField.getText();
String category = categoryField.getText();
int quantity;

try {
quantity = Integer.parseInt(quantityField.getText());
} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(null,
"Quantity must be a number!");
return;
}

try {

Conn c = new Conn();

String query = "INSERT INTO books (serial_no, title, author, category, quantity, available_quantity, book_type) " +
"VALUES ('" + serial + "','" + title + "','" + author + "','" + category + "'," +
quantity + "," + quantity + ",'" + type + "')";

c.s.executeUpdate(query);

JOptionPane.showMessageDialog(null,
type + " Added Successfully!");


serialField.setText("");
titleField.setText("");
authorField.setText("");
categoryField.setText("");
quantityField.setText("");

} catch (Exception e) {
JOptionPane.showMessageDialog(null,
"Error: Serial No may already exist!");
}
}

if (ae.getSource() == backButton) {
setVisible(false);
new AdminHome();
}
}
}