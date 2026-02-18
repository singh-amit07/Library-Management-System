package com.library;

import java.sql.*;

public class Conn {

Connection c;
Statement s;

public Conn() {

try {

c = DriverManager.getConnection(
"jdbc:mysql://localhost:3306/LibraryeManagementSystem",
"root",
"Pass2626789@"
);

s = c.createStatement();

System.out.println("Database Connected Successfully!");

} catch (Exception e) {
System.out.println("Connection Error!");
e.printStackTrace();
}
}
}
