package com.library;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class OverdueReturns extends JFrame {

JTable table;

OverdueReturns() {

setTitle("Overdue Returns");
setLayout(new BorderLayout());

String[] columns = {
"Issue ID", "Member ID",
"Book ID", "Due Date"
};

String[][] data = new String[100][4];

try {

Conn c = new Conn();

ResultSet rs = c.s.executeQuery(
"SELECT issue_id, member_id, book_id, due_date " +
"FROM issue_book WHERE status='Issued' AND due_date < CURDATE()");

int i = 0;

while (rs.next()) {

data[i][0] = rs.getString("issue_id");
data[i][1] = rs.getString("member_id");
data[i][2] = rs.getString("book_id");
data[i][3] = rs.getString("due_date");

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