package com.library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;

public class UpdateMembership extends JFrame implements ActionListener {

JTextField memberNoField, nameField, emailField, phoneField, addressField;
JRadioButton sixMonth, oneYear, twoYear;
ButtonGroup durationGroup;
JButton searchButton, extendButton, cancelButton, backButton;

UpdateMembership() {

setTitle("Update Membership");
setLayout(null);

JLabel heading = new JLabel("Update Membership");
heading.setBounds(120, 20, 250, 30);
heading.setFont(new Font("Arial", Font.BOLD, 20));
add(heading);

JLabel memberNo = new JLabel("Membership No:");
memberNo.setBounds(40, 70, 120, 30);
add(memberNo);

memberNoField = new JTextField();
memberNoField.setBounds(170, 70, 120, 30);
add(memberNoField);

searchButton = new JButton("Search");
searchButton.setBounds(300, 70, 80, 30);
searchButton.addActionListener(this);
add(searchButton);

JLabel name = new JLabel("Name:");
name.setBounds(40, 120, 120, 30);
add(name);

nameField = new JTextField();
nameField.setBounds(170, 120, 180, 30);
nameField.setEditable(false);
add(nameField);

JLabel email = new JLabel("Email:");
email.setBounds(40, 160, 120, 30);
add(email);

emailField = new JTextField();
emailField.setBounds(170, 160, 180, 30);
emailField.setEditable(false);
add(emailField);

JLabel phone = new JLabel("Phone:");
phone.setBounds(40, 200, 120, 30);
add(phone);

phoneField = new JTextField();
phoneField.setBounds(170, 200, 180, 30);
phoneField.setEditable(false);
add(phoneField);

JLabel address = new JLabel("Address:");
address.setBounds(40, 240, 120, 30);
add(address);

addressField = new JTextField();
addressField.setBounds(170, 240, 180, 30);
addressField.setEditable(false);
add(addressField);


sixMonth = new JRadioButton("6 Months");
oneYear = new JRadioButton("1 Year");
twoYear = new JRadioButton("2 Years");

sixMonth.setBounds(60, 280, 100, 30);
oneYear.setBounds(170, 280, 100, 30);
twoYear.setBounds(280, 280, 100, 30);

durationGroup = new ButtonGroup();
durationGroup.add(sixMonth);
durationGroup.add(oneYear);
durationGroup.add(twoYear);

add(sixMonth);
add(oneYear);
add(twoYear);

extendButton = new JButton("Extend");
extendButton.setBounds(60, 330, 100, 30);
extendButton.addActionListener(this);
add(extendButton);

cancelButton = new JButton("Cancel Membership");
cancelButton.setBounds(170, 330, 160, 30);
cancelButton.addActionListener(this);
add(cancelButton);

backButton = new JButton("Back");
backButton.setBounds(120, 380, 120, 30);
backButton.addActionListener(this);
add(backButton);

setSize(450, 480);
setLocation(500, 150);
setVisible(true);
}

public void actionPerformed(ActionEvent ae) {

if (ae.getSource() == searchButton) {

try {
Conn c = new Conn();

ResultSet rs = c.s.executeQuery(
"SELECT * FROM members WHERE membership_number = '" +
memberNoField.getText() + "'");

if (rs.next()) {

nameField.setText(rs.getString("name"));
emailField.setText(rs.getString("email"));
phoneField.setText(rs.getString("phone"));
addressField.setText(rs.getString("address"));

} else {
JOptionPane.showMessageDialog(null,
"Member not found!");
}

} catch (Exception e) {
e.printStackTrace();
}
}

if (ae.getSource() == extendButton) {

int months = 0;

if (sixMonth.isSelected()) months = 6;
else if (oneYear.isSelected()) months = 12;
else if (twoYear.isSelected()) months = 24;
else {
JOptionPane.showMessageDialog(null,
"Select duration!");
return;
}

LocalDate newExpiry = LocalDate.now().plusMonths(months);

try {

Conn c = new Conn();

String query = "UPDATE members SET duration_months=" +
months + ", expiry_date='" + newExpiry +
"', status='Active' WHERE membership_number='" +
memberNoField.getText() + "'";

c.s.executeUpdate(query);

JOptionPane.showMessageDialog(null,
"Membership Extended!\nNew Expiry: " + newExpiry);

} catch (Exception e) {
e.printStackTrace();
}
}

if (ae.getSource() == cancelButton) {

try {

Conn c = new Conn();

String query = "UPDATE members SET status='Cancelled' WHERE membership_number='" +
memberNoField.getText() + "'";

c.s.executeUpdate(query);

JOptionPane.showMessageDialog(null,
"Membership Cancelled!");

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
