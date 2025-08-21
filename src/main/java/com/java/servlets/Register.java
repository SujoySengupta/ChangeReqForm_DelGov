package com.java.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.java.connector.*;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class Register extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String username = request.getParameter("user");
		String password = request.getParameter("pass");
		String repass = request.getParameter("repass");
		String email = request.getParameter("emailAdd");
		if (password.equals(repass)) {
			try (Connection conn = DriverManager.getConnection(DBConnector.getURL(), DBConnector.getUser(),
					DBConnector.getPassword())) {
				PreparedStatement stmt;
				String checkSql = "select user, pass from users where user = '"+username+"' and pass = '"+password+"'";
				Statement state = conn.createStatement();
				ResultSet set = state.executeQuery(checkSql);
				
				
				if(set.next()) {
					
					PrintWriter out = response.getWriter();
				    out.println("<html><body>");
				    out.println("<p>User already exists!</p>");
				    out.println("<p>Redirecting you to the login page...</p>");
				    out.println("<script>setTimeout(function(){ window.location.href = 'userLogin.jsp'; }, 4000);</script>");
				    out.println("</body></html>");
				
				
				}
				else {
					String sql = "INSERT INTO users (user, pass) VALUES (?, ?)";
					stmt= conn.prepareStatement(sql);
					stmt.setString(1, username);
					stmt.setString(2, password);
					stmt.executeUpdate();
					response.getWriter().println("Registration successful");
					
					response.sendRedirect("userLogin.jsp");
				}
				
				
			} catch (SQLException e) {
				response.getWriter().println("Error: " + e.getMessage());
			}
		} else {
			response.sendRedirect("newUser.jsp");

		}

	}

}
