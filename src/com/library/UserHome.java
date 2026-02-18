package com.library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UserHome extends JFrame implements ActionListener {

JButton viewBooks, issueBook, returnBook, logout;

UserHome() {

setTitle("User Dashboard");
setLayout(null);

JLabel heading = new JLabel("User Dashboard");
heading.setBounds(130, 20, 300, 30);
heading.setFont(new Font("Arial", Font.BOLD, 22));
add(heading);

viewBooks = new JButton("View Books");
viewBooks.setBounds(100, 80, 200, 30);
viewBooks.addActionListener(this);
add(viewBooks);

issueBook = new JButton("Issue Book");
issueBook.setBounds(100, 130, 200, 30);
issueBook.addActionListener(this);
add(issueBook);

returnBook = new JButton("Return Book");
returnBook.setBounds(100, 180, 200, 30);
returnBook.addActionListener(this);
add(returnBook);

logout = new JButton("Logout");
logout.setBounds(100, 230, 200, 30);
logout.addActionListener(this);
add(logout);

setSize(400, 350);
setLocation(500, 200);
setVisible(true);
}

public void actionPerformed(ActionEvent ae) {

if (ae.getSource() == viewBooks) {
setVisible(false);
new ViewBooks();
}

if (ae.getSource() == issueBook) {
setVisible(false);
new SearchBook();
}


if (ae.getSource() == returnBook) {
setVisible(false);
new ReturnBook();
}

if (ae.getSource() == logout) {
setVisible(false);
new UserLogin();
}
}
}
