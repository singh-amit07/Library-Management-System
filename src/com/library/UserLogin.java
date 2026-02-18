package com.library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UserLogin extends JFrame implements ActionListener {

JTextField usernameField;
JPasswordField passwordField;
JButton loginButton, backButton;

UserLogin() {

setTitle("User Login");
setLayout(null);

JLabel heading = new JLabel("User Login");
heading.setBounds(150, 20, 200, 30);
heading.setFont(new Font("Arial", Font.BOLD, 22));
add(heading);

JLabel username = new JLabel("Username:");
username.setBounds(50, 100, 100, 30);
add(username);

usernameField = new JTextField();
usernameField.setBounds(150, 100, 180, 30);
add(usernameField);

JLabel password = new JLabel("Password:");
password.setBounds(50, 150, 100, 30);
add(password);

passwordField = new JPasswordField();
passwordField.setBounds(150, 150, 180, 30);
add(passwordField);

loginButton = new JButton("Login");
loginButton.setBounds(80, 220, 100, 30);
loginButton.addActionListener(this);
add(loginButton);

backButton = new JButton("Back");
backButton.setBounds(200, 220, 100, 30);
backButton.addActionListener(this);
add(backButton);

setSize(400, 350);
setLocation(500, 200);
setVisible(true);
}

public void actionPerformed(ActionEvent ae) {

if (ae.getSource() == loginButton) {

String username = usernameField.getText();
String password = new String(passwordField.getPassword());

try {

Conn c = new Conn();

PreparedStatement pst = c.c.prepareStatement(
"SELECT * FROM users WHERE username=? AND password=?");

pst.setString(1, username);
pst.setString(2, password);

ResultSet rs = pst.executeQuery();


if (rs.next()) {

JOptionPane.showMessageDialog(null,
"User Login Successful!");

setVisible(false);
new UserHome();

} else {

JOptionPane.showMessageDialog(null,
"Invalid Credentials!");
}

} catch (Exception e) {
e.printStackTrace();
}
}

if (ae.getSource() == backButton) {
setVisible(false);
new AdminLogin();
}
}
}