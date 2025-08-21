package com.java.connector;

//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.ResultSet;
//import java.sql.SQLException;
import java.sql.*;

public class DBConnector {
//	public static void main(String[] args) {
//	    try {
//	        Class.forName("org.postgresql.Driver");
//	        Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/internship", "postgres", "sujoy");
//	        System.out.println(conn != null ? "Connected successfully!" : "Connection failed!");
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	}

	private static final String URL = "jdbc:mysql://localhost:3306/internship";
	private static final String USER = "root";
	private static final String PASSWORD = "sujoy";


	public static String getURL() {
		return URL;
	}

	public static String getUser() {
		return USER;
	}

	public static String getPassword() {
		return PASSWORD;
	}

	public static Connection getConnection() throws ClassNotFoundException {
		try {

			Class.forName("com.mysql.cj.jdbc.Driver"); // Corrected driver name
			System.out.println("Driver found");

			Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
			System.out.println("Connection made");

			return conn; // Return the actual connection
		} catch (SQLException e) {
			System.out.println(e);
		}
		return null;
	}

}
