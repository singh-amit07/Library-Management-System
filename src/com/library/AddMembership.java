package com.library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;

public class AddMembership extends JFrame implements ActionListener {

JTextField memberNoField, nameField, emailField, phoneField, addressField;
JRadioButton sixMonth, oneYear, twoYear;
ButtonGroup durationGroup;
JButton addButton, backButton;

AddMembership() {

setTitle("Add Membership");
setLayout(null);

JLabel heading = new JLabel("Add Membership");
heading.setBounds(120, 20, 250, 30);
heading.setFont(new Font("Arial", Font.BOLD, 20));
add(heading);

JLabel memberNo = new JLabel("Membership No:");
memberNo.setBounds(40, 70, 120, 30);
add(memberNo);

memberNoField = new JTextField();
memberNoField.setBounds(170, 70, 180, 30);
add(memberNoField);

JLabel name = new JLabel("Name:");
name.setBounds(40, 110, 120, 30);
add(name);

nameField = new JTextField();
nameField.setBounds(170, 110, 180, 30);
add(nameField);

JLabel email = new JLabel("Email:");
email.setBounds(40, 150, 120, 30);
add(email);

emailField = new JTextField();
emailField.setBounds(170, 150, 180, 30);
add(emailField);

JLabel phone = new JLabel("Phone:");
phone.setBounds(40, 190, 120, 30);
add(phone);

phoneField = new JTextField();
phoneField.setBounds(170, 190, 180, 30);
add(phoneField);

JLabel address = new JLabel("Address:");
address.setBounds(40, 230, 120, 30);
add(address);

addressField = new JTextField();
addressField.setBounds(170, 230, 180, 30);
add(addressField);


sixMonth = new JRadioButton("6 Months");
oneYear = new JRadioButton("1 Year");
twoYear = new JRadioButton("2 Years");

sixMonth.setBounds(60, 270, 100, 30);
oneYear.setBounds(170, 270, 100, 30);
twoYear.setBounds(280, 270, 100, 30);

sixMonth.setSelected(true);

durationGroup = new ButtonGroup();
durationGroup.add(sixMonth);
durationGroup.add(oneYear);
durationGroup.add(twoYear);

add(sixMonth);
add(oneYear);
add(twoYear);

addButton = new JButton("Add");
addButton.setBounds(80, 320, 120, 30);
addButton.addActionListener(this);
add(addButton);

backButton = new JButton("Back");
backButton.setBounds(220, 320, 120, 30);
backButton.addActionListener(this);
add(backButton);

setSize(450, 420);
setLocation(500, 150);
setVisible(true);
}

public void actionPerformed(ActionEvent ae) {

if (ae.getSource() == addButton) {

if (memberNoField.getText().isEmpty() ||
nameField.getText().isEmpty() ||
emailField.getText().isEmpty() ||
phoneField.getText().isEmpty() ||
addressField.getText().isEmpty()) {

JOptionPane.showMessageDialog(null,
"All fields are mandatory!");
return;
}

int months = 6;

if (oneYear.isSelected()) {
months = 12;
} else if (twoYear.isSelected()) {
months = 24;
}

LocalDate today = LocalDate.now();
LocalDate expiry = today.plusMonths(months);

try {

Conn c = new Conn();

String query = "INSERT INTO members (membership_number, name, email, phone, address, duration_months, expiry_date) VALUES ('" +
memberNoField.getText() + "','" +
nameField.getText() + "','" +
emailField.getText() + "','" +
phoneField.getText() + "','" +
addressField.getText() + "'," +
months + ",'" +
expiry + "')";

c.s.executeUpdate(query);

JOptionPane.showMessageDialog(null,
"Membership Added Successfully!\nExpiry: " + expiry);

memberNoField.setText("");
nameField.setText("");
emailField.setText("");
phoneField.setText("");
addressField.setText("");

} catch (Exception e) {
JOptionPane.showMessageDialog(null,
"Membership number already exists!");
}
}

if (ae.getSource() == backButton) {
setVisible(false);
new AdminHome();
}
}
}
