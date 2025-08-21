package com.java.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.java.connector.DBConnector;
//import com.mysql.cj.protocol.Resultset;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/extraComms")
public class CommentAdder extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String content = request.getParameter("content");
        String user = (String) request.getParameter("username");
        System.out.println(user);
        String parentId = request.getParameter("changeReqId");
        
        try (Connection conn = DriverManager.getConnection(
                DBConnector.getURL(), DBConnector.getUser(), DBConnector.getPassword())) {
            
            String sql = "INSERT INTO comments (parentId, user, content) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            if (parentId != null && !parentId.isEmpty()) {
                stmt.setInt(1, Integer.parseInt(parentId));
            } else {
                stmt.setNull(1, java.sql.Types.INTEGER);
            }
            
            stmt.setString(2, user);
            stmt.setString(3, content);
            
            stmt.executeUpdate();
//            response.sendRedirect("viewComments.jsp?requestId=" + parentId);
            
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }

}
