package com.connectio;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
	static Connection con;

	static public Connection connection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase", "root", "root");
		} catch (Exception e) {
			System.out.println(e);
		}
		return con;
	}
}
