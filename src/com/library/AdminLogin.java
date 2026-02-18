package com.library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminLogin extends JFrame implements ActionListener {

JTextField usernameField;
JPasswordField passwordField;
JButton loginButton;
JButton userLoginButton;


AdminLogin() {

setTitle("Library Management - Admin Login");
setLayout(null);

JLabel title = new JLabel("Admin Login");
title.setBounds(150, 20, 200, 30);
title.setFont(new Font("Arial", Font.BOLD, 22));
add(title);

JLabel usernameLabel = new JLabel("Username:");
usernameLabel.setBounds(50, 80, 100, 30);
add(usernameLabel);

usernameField = new JTextField();
usernameField.setBounds(150, 80, 180, 30);
add(usernameField);

JLabel passwordLabel = new JLabel("Password:");
passwordLabel.setBounds(50, 130, 100, 30);
add(passwordLabel);

passwordField = new JPasswordField();
passwordField.setBounds(150, 130, 180, 30);
add(passwordField);

loginButton = new JButton("Login");
loginButton.setBounds(150, 180, 100, 30);
loginButton.addActionListener(this);
add(loginButton);

userLoginButton = new JButton("User Login");
userLoginButton.setBounds(260, 180, 120, 30);
userLoginButton.addActionListener(this);
add(userLoginButton);


setSize(400, 300);
setLocation(500, 200);
setVisible(true);
}

public void actionPerformed(ActionEvent ae) {

// Admin Login Button Logic
if (ae.getSource() == loginButton) {

String username = usernameField.getText();
String password = new String(passwordField.getPassword());

try {

Conn c = new Conn();

PreparedStatement pst = c.c.prepareStatement(
"SELECT * FROM admin WHERE username = ? AND password = ?");

pst.setString(1, username);
pst.setString(2, password);

ResultSet rs = pst.executeQuery();


if (rs.next()) {

JOptionPane.showMessageDialog(null, "Login Successful!");
setVisible(false);
new AdminHome();

} else {

JOptionPane.showMessageDialog(null, "Invalid Username or Password");

}

} catch (Exception e) {
e.printStackTrace();
}
}


if (ae.getSource() == userLoginButton) {
setVisible(false);
new UserLogin();
}
}


public static void main(String[] args) {
new AdminLogin();
}
}