package com.java.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import com.java.connector.DBConnector;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.util.Collections;

@WebServlet("/userRequests")
public class UserRequests extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        String userName = request.getParameter("user"); 
        HttpSession session = request.getSession();
        
        System.out.println("Session Attributes: " + Collections.list(session.getAttributeNames()));
        
        String loggedInUser = (String) session.getAttribute("username");
        if (loggedInUser == null) {
            loggedInUser = (String) session.getAttribute("loggedInUser");
        }
        
        if (loggedInUser == null) {
            response.sendRedirect("userLogin.jsp");
            return;
        }

        try (Connection conn = DriverManager.getConnection(
                DBConnector.getURL(), DBConnector.getUser(), DBConnector.getPassword())) {
            PrintWriter out = response.getWriter();
            
            out.println("<html><head>");
            out.println("<link rel='stylesheet' href='/ChangeReqForm_DelGov/CSS Files/adminStyle.css'>");
            out.println("</head><body>");
            
            out.println("<div class='header'>");
            out.println("<br>");
            out.println("<h1>DELHI GOVERNMENT</h1>");
            out.println("<h3>Change Requests by " + userName + "</h3>");
            out.println("</div>");

            String sql = "SELECT * FROM change_request_form WHERE reqBy=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, userName);
            ResultSet rs = stmt.executeQuery();

            out.println("<table class='styled-table'>");
            out.println("<tr><th>Project name</th><th>Change request</th><th>Request by</th><th>Date Request</th>" +
                       "<th>Description</th><th>Reason</th><th>Impact analysis</th>" +
                       "<th>Tech Detail</th><th>Resource Request</th><th>PDF File</th><th>Project Approval</th><th>Remarks</th></tr>");

            while (rs.next()) {
                int flagValue = rs.getInt("flag");
                out.println("<tr><td>" + rs.getString(1) + "</td><td>" + rs.getInt(2) + "</td><td>"
                    + rs.getString(3) + "</td><td>" + rs.getDate(4) + "</td><td>" + rs.getString(5) + "</td><td>"
                    + rs.getString(6) + "</td><td>" + rs.getString(7) + "</td><td>" + rs.getString(8) + "</td><td>"
                    + rs.getString(9) + "</td>");
                if(rs.getBlob(12) != null) {
                out.println("<td><a href='DownloadServlet?id=" + rs.getInt("changeReq") + "'>" + rs.getString("reqBy") + "</a></td><td>");
                }
                else {
                	out.println("<td>Null</td><td>");
                }
                if(flagValue == 0) {
                    out.println("<form action='UpdateServlet' method='POST'>");
                    out.println("<input type='hidden' name='requestId' value='" + rs.getInt(2) + "'>");
                    out.println("<select name='status'>");
                    out.println("<option value='0'" + (flagValue == 0 ? " selected" : "") + ">Pending</option>");
                    out.println("<option value='1'" + (flagValue == 1 ? " selected" : "") + ">Approved</option>");
                    out.println("<option value='2'" + (flagValue == 2 ? " selected" : "") + ">Rejected</option>");
                    out.println("</select></td>");
                } else {
                    if(flagValue == 1) {
                        out.println("<span style=\"color: green;\">Accepted</span>");
                    } else if(flagValue == 2) {
                        out.println("<span style=\"color: red;\">Rejected</span>");
                    }
                }
                if(flagValue == 0) {
                out.println("<td><textarea name='comment' rows='2' cols='20'></textarea></td>");
                out.println("<td><input type='submit' value='Update'></td>");
                }
                out.println("<td><button type='button' onclick=\"window.parent.location.href='viewComments.jsp?requestId=" + rs.getInt(2) + "'\">View Comments</button></td>");
                out.println("</form>");
                out.println("</tr>");
            }
            
            out.println("</table>");
            
            // Check if admin and handle navigation
            boolean isAdmin = "Sujoy".equals(loggedInUser);
            out.println("<br><button onclick='window.parent.location.href=\"" + 
                       (isAdmin ? "theAdmin.jsp" : "UserHomePage.jsp") + 
                       "\"'>Back to " + (isAdmin ? "Admin Dashboard" : "Home Page") + "</button>");
            
            out.println("</body></html>");
        } catch (SQLException e) {
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
