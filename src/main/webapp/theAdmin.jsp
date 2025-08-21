<%@page import="com.java.servlets.Login"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" %>

<!DOCTYPE html>
<html lang="en-US">
<head>
    <title>Administrator Page</title>
    <link rel="stylesheet" href="CSS Files/adminStyle.css">
    
    <style>
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid black; padding: 8px; text-align: center; }
    </style>
</head>
<body>
<%
Boolean adminFlag2 = (Boolean)getServletContext().getAttribute("adminFlag1");
if(adminFlag2 == null || !adminFlag2) {
	response.sendRedirect("userLogin.jsp");
}else {
%>
<iframe src="admin" width="100%" height="620px" style="border: none;"></iframe>
<%
}
%>
<br>
<button onclick="window.location.href='userLogin.jsp'">Click here to logout</button>



</body>
</html>