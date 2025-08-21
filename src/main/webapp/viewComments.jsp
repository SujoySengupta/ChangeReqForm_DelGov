<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Request Comments</title>
    <link rel="stylesheet" href="CSS Files/adminStyle.css">
</head>
<body>
      
    <iframe src="commentView?requestId=<%= request.getParameter("requestId") %>" 
            width="100%" height="618px" style="border: none;"></iframe>
    
    <div class="button-container">
    <% 
    String username = (String) session.getAttribute("loggedInUser");
    if(username != null) {
        if(username.equals("Sujoy")) {
    %>
        <button onclick="window.location.href='theAdmin.jsp'">Back to Admin Dashboard</button>
    <%
        } else {
    %>
        <button onclick="window.location.href='UserHomePage.jsp'">Back to Home Page</button>
    <%
        }
    } else {
        response.sendRedirect("userLogin.jsp");
    }
    %>
    </div>
</body>
</html>