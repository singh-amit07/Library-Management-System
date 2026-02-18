package com.library;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ActiveIssues extends JFrame {

JTable table;

ActiveIssues() {

setTitle("Active Issues");
setLayout(new BorderLayout());

String[] columns = {
"Issue ID", "Member ID", "Book ID",
"Issue Date", "Due Date", "Status"
};

String[][] data = new String[100][6];

try {

Conn c = new Conn();

ResultSet rs = c.s.executeQuery(
"SELECT * FROM issue_book WHERE status='Issued'");

int i = 0;

while (rs.next()) {

data[i][0] = rs.getString("issue_id");
data[i][1] = rs.getString("member_id");
data[i][2] = rs.getString("book_id");
data[i][3] = rs.getString("issue_date");
data[i][4] = rs.getString("due_date");
data[i][5] = rs.getString("status");

i++;
}

} catch (Exception e) {
e.printStackTrace();
}

table = new JTable(data, columns);

add(new JScrollPane(table), BorderLayout.CENTER);

JButton back = new JButton("Back");
back.addActionListener(e -> {
setVisible(false);
new AdminHome();
});

add(back, BorderLayout.SOUTH);

setSize(800, 400);
setLocation(350, 200);
setVisible(true);
}
}