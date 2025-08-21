package com.java.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.java.connector.DBConnector;


import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin")
public class AdminPage extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		HttpSession session = request.getSession();
		String adminName = (String) session.getAttribute("username");
		
		
		try (Connection conn = DriverManager.getConnection(DBConnector.getURL(), DBConnector.getUser(),
				DBConnector.getPassword())) {
			PrintWriter out = response.getWriter();
			out.println("<html><head><link rel='stylesheet' href='/ChangeReqForm_DelGov/CSS Files/adminStyle.css'></head><body>");
			out.println("<br>\r\n"
					+ "<div class=\"header\">\r\n"
					+ "    <h1>DELHI GOVERNMENT</h1>\r\n"
					+ "    <h3>ADMINISTRATOR PAGE</h3>\r\n"
					+ "    <p>Welcome, "+(adminName)+"!</p>\r\n"
					+ "</div>\r\n"
					+ "<br>");
			out.println("<h2>Admin Dashboard</h2>");

			out.println("<h3>Users</h3>");
			String userQuery = "SELECT * FROM users";
			PreparedStatement userStmt = conn.prepareStatement(userQuery);
			ResultSet userRs = userStmt.executeQuery();
			out.println("<table class='styled-table'>");
			out.println("<tr><th>Id</th><th>User</th><th>Total Requests</th></tr>");
			while (userRs.next()) {
			    String userName = userRs.getString("user");
			    String countQuery = "SELECT COUNT(*) as count FROM change_request_form WHERE reqBy=?";
			    PreparedStatement countStmt = conn.prepareStatement(countQuery);
			    countStmt.setString(1, userName);
			    ResultSet countRs = countStmt.executeQuery();
			    int requestCount = 0;
			    if(countRs.next()) {
			        requestCount = countRs.getInt("count");
			    }
			    
			    out.println("<tr><td>" + userRs.getInt("id") + "</td><td>" +
			        "<a href='userRequests?user=" + userName + "'>" + userName + "</a>" +
			        "</td><td>" + requestCount + "</td></tr>");
			}
			out.println("</table>");


			out.println("</body></html>");
		} catch (SQLException e) {
			response.getWriter().println("Error: " + e.getMessage());
		}
		
	}

}

