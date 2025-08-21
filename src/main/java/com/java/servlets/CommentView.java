package com.java.servlets;


import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.java.connector.DBConnector;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/commentView")
public class CommentView extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String requestId = request.getParameter("requestId");
        
        try (Connection conn = DriverManager.getConnection(
                DBConnector.getURL(), DBConnector.getUser(), DBConnector.getPassword())) {
            PrintWriter out = response.getWriter();
            String sql = "SELECT c.*, " +
                        "(SELECT COUNT(*) FROM change_request_form WHERE changeReq = ?) as totalComments FROM change_request_form c " +
                        "WHERE c.changeReq = ?";
                        
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, requestId);
            stmt.setString(2, requestId);
            ResultSet rs = stmt.executeQuery();

            out.println("<head>");
            out.println("<link rel='stylesheet' href='/ChangeReqForm_DelGov/CSS Files/adminStyle.css'>");
            out.println("<style>");
            out.println(".comment-card { background: white; padding: 20px; margin: 20px; border-radius: 10px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }");
            out.println(".comment-header { font-weight: bold; color: #004080; margin-bottom: 10px; }");
            out.println(".comment-body { margin: 10px 0; padding: 10px; background: #f5f5f5; border-radius: 4px; }");
            out.println(".status-badge { padding: 5px 10px; border-radius: 15px; color: white; }");
            out.println(".status-pending { background-color: #f5c71a; }");
            out.println(".status-approved { background-color: #008000; }");
            out.println(".status-rejected { background-color: #FF0000; }");
            out.println(".comment-thread { margin-left: 20px; border-left: 2px solid #ddd; padding-left: 20px; }");
            out.println(".comment { background: #f9f9f9; padding: 10px; margin: 10px 0; border-radius: 5px; }");
            out.println(".comment-meta { color: #666; font-size: 0.9em; margin-bottom: 5px; }");
            out.println(".reply-form { margin: 10px 0; }");
            out.println("</style>");
            out.println("</head><body>");
            out.println("<div class=\"header\">\r\n"
            		+ "        <br>\r\n"
            		+ "        <h1>DELHI GOVERNMENT</h1>\r\n"
            		+ "        <h3>REQUEST DETAILS</h3>\r\n"
            		+ "    </div>");

            if (rs.next()) {
                String status = "";
                String statusClass = "";
                switch(rs.getInt("flag")) {
                    case 0: 
                        status = "Pending"; 
                        statusClass = "status-pending";
                        break;
                    case 1: 
                        status = "Approved"; 
                        statusClass = "status-approved";
                        break;
                    case 2: 
                        status = "Rejected"; 
                        statusClass = "status-rejected";
                        break;
                }

                out.println("<div class='comment-card'>");
                out.println("<div class='comment-header'>");
                out.println("<h2>Change Request Detail - " + rs.getInt("changeReq") + "</h2>");
                out.println("</div>");
                
                out.println("<div class='comment-body'>");
                out.println("<p><strong>Project Name:</strong> " + rs.getString("projName") + "</p>");
                out.println("<p><strong>Requested By:</strong> " + rs.getString("reqBy") + "</p>");
                out.println("<p><strong>Date:</strong> " + rs.getDate("dateReq") + "</p>");
                out.println("<p><strong>Status:</strong> <span class='status-badge " + statusClass + "'>" + status + "</span></p>");
                out.println("<p><strong>Admin Comment:</strong></p>");
                out.println("<div class='comment-text'>" + 
                    (rs.getString("adminComment") != null ? rs.getString("adminComment") : "No comments yet") + 
                    "</div>");
                out.println("<h3> Add Another Comment: </h3>");
                out.println("<div class='comments-section'>");

                out.println("<form action='extraComms' method='POST' class='comment-form'>");
                out.println("<input type='hidden' name='changeReqId' value='" + requestId + "'>");
                out.println("<textarea name='content' rows='4' cols='50' placeholder='Add a comment'></textarea><br>");
                out.println("<input type='submit' value='Post Comment'>");
                out.println("</form>");

                String commentsSql =
                                   "  SELECT * FROM comments WHERE parentId = ? ";

                
                PreparedStatement commentsStmt = conn.prepareStatement(commentsSql);
                commentsStmt.setString(1, requestId);
                ResultSet commentsRs = commentsStmt.executeQuery();

                while (commentsRs.next()) {
                    String marginStyle = "margin-left: 10px;";
                    
                    out.println("<div class='comment' style='" + marginStyle + "'>");
                    out.println("<div class='comment-meta'>");
                    out.println("Posted by " + commentsRs.getString("user"));
                    out.println(" on " + commentsRs.getTimestamp("postAt"));
                    out.println("</div>");
                    out.println("<div class='comment-content'>");
                    out.println(commentsRs.getString("content"));
                    out.println("</div>");

                    out.println("<form action='extraComms' method='POST' class='reply-form'>");
                    out.println("<input type='hidden' name='parentId' value='" + commentsRs.getInt("id") + "'>");
                    out.println("<input type='hidden' name='changeReqId' value='" + requestId + "'>");
                    out.println("<textarea name='content' rows='2' cols='40' placeholder='Reply to this comment'></textarea><br>");
//                    out.println("<form action='commentView' method='GET'");
                    out.println("<input type='submit' value='Reply'>");
//                    out.println("</form>");
                    out.println("</form>");
                    
                    out.println("</div>");
                }

                out.println("</div>");
//                response.setIntHeader("Refresh", 5);
            } else {
                out.println("<p>No record found</p>");
            }
       
            out.println("</div>");
            
            out.println("</body>");
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
