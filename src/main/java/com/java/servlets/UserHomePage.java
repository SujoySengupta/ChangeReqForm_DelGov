package com.java.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.java.connector.DBConnector;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/HomePage")
public class UserHomePage extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        String userName = (String) session.getAttribute("username");
        session.setAttribute("userName2", userName);

        try (Connection conn = DriverManager.getConnection(DBConnector.getURL(), DBConnector.getUser(),
                DBConnector.getPassword())) {
            PrintWriter out = resp.getWriter();
            out.println("<html><head>");
            out.println("<link rel='stylesheet' href='/ChangeReqForm_DelGov/CSS Files/UserHomePage.css'>");
            out.println("<style>");
            out.println(".weather-widget { background: #f5f5f5; padding: 20px; border-radius: 10px; margin: 20px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }");
            out.println(".weather-info { display: flex; align-items: center; padding: 10px; }");
            out.println("</style>");
            out.println("</head><body>");
            out.println("<div class='header'>");
            out.println("<h1>DELHI GOVERNMENT</h1>");
            out.println("<h3>USER PAGE</h3>");
            out.println("<p>Welcome, " + userName + "!</p>");
            out.println("</div>");

            // Weather Widget using iframe to load Weather_shower servlet
            out.println("<div class='weather-widget'>");
            out.println("<h3>Weather in New Delhi</h3>");
            out.println("<iframe src='weather' style='width:100%; height:230px; border:none;'></iframe>");
            out.println("</div>");
            
            out.println("<br>");
            out.println("<h2>Record of Request Forms</h2>");
            String sql = "SELECT * FROM change_request_form WHERE reqBy=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, userName);
            ResultSet rs = stmt.executeQuery();

            out.println("<table class='styled-table'>");
            out.println("<tr><th>Project name</th><th>Change request</th><th>Request by</th><th>Date Request</th>" +
                       "<th>Description</th><th>Reason</th><th>Impact analysis</th>" +
                       "<th>Tech Detail</th><th>Resource Request</th><th>PDF File</th></tr>");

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
                    out.println("<br>");
                    out.println("<span style=\"color: blue;\">Pending</span>");
                } else {
                    if(flagValue == 1) {
                        out.println("<span style=\"color: green;\">Accepted</span>");
                    } else if(flagValue == 2) {
                        out.println("<span style=\"color: red;\">Rejected</span>");
                    }
                }
               
                out.println("<td><button type='button' onclick=\"window.parent.location.href='viewComments.jsp?requestId=" + rs.getInt(2) + "'\">View Comments</button></td>");
                out.println("</form>");
                out.println("</tr>");
            }
            
            out.println("</table>");
//            out.println("<br><button onclick='window.location.href=\"admin\"'>Back to Home Page</button>");
            out.println("</body></html>");
		
		} catch (SQLException e) {
			resp.getWriter().println("Database Error: " + e.getMessage());
		}
		
	}
}
