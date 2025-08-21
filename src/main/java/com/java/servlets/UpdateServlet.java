package com.java.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.java.connector.DBConnector;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try (Connection conn = DriverManager.getConnection(
                DBConnector.getURL(), DBConnector.getUser(), DBConnector.getPassword())) {
            
            String requestId = request.getParameter("requestId");
            String status = request.getParameter("status");
            String comment = request.getParameter("comment");
            String sql = "UPDATE change_request_form SET flag=?, adminComment=? WHERE changeReq=?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, Integer.parseInt(status));
                stmt.setString(2, comment);
                stmt.setInt(3, Integer.parseInt(requestId));
                stmt.executeUpdate();
            }
            response.sendRedirect("admin");
            
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}