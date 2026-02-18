package com.library;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ViewBooks extends JFrame {

JTable table;

ViewBooks() {

setTitle("View Books");
setLayout(new BorderLayout());

String[] columnNames = {
"ID", "Title", "Author", "Category", "Quantity", "Available"
};

String[][] data = new String[100][6]; // temporary size

try {

Conn c = new Conn();
ResultSet rs = c.s.executeQuery("SELECT * FROM books");

int i = 0;

while (rs.next()) {

data[i][0] = rs.getString("book_id");
data[i][1] = rs.getString("title");
data[i][2] = rs.getString("author");
data[i][3] = rs.getString("category");
data[i][4] = rs.getString("quantity");
data[i][5] = rs.getString("available_quantity");

i++;
}

} catch (Exception e) {
e.printStackTrace();
}

table = new JTable(data, columnNames);

JScrollPane sp = new JScrollPane(table);
add(sp, BorderLayout.CENTER);

JButton back = new JButton("Back");
back.addActionListener(e -> {
setVisible(false);
new AdminHome();
});

add(back, BorderLayout.SOUTH);

setSize(700, 400);
setLocation(400, 200);
setVisible(true);
}
}
