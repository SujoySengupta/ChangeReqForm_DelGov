package com.java.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.java.connector.DBConnector;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	boolean adminFlag1 = false;
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String username = request.getParameter("username").trim();
		String password = request.getParameter("password").trim();
		getServletContext().setAttribute("adminFlag1", Boolean.FALSE);

		try (Connection conn = DriverManager.getConnection(DBConnector.getURL(), DBConnector.getUser(),
				DBConnector.getPassword())) {
			HttpSession session = request.getSession();
			
			String sql = "SELECT user,pass from users where user = ? and pass = ?";
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setString(1, username);
			stmt.setString(2, password);
			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				// Set both attributes for compatibility
				session.setAttribute("username", username);
				session.setAttribute("loggedInUser", username); // Add this line
				
				if(username.equals("Sujoy") && password.equals("1234")) {
					getServletContext().setAttribute("adminFlag1", Boolean.TRUE);
					response.sendRedirect("theAdmin.jsp");
				} else {
					response.sendRedirect("UserHomePage.jsp");
				}
			} else {
				response.getWriter().println("Invalid credentials");
			}
		} catch (SQLException e) {
			response.getWriter().println("Error: " + e.getMessage());
		}
	}

}
