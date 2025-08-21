<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <% 
   String message = (String) request.getAttribute("message");
   String nextPage = (String) request.getAttribute("nextPage"); 
%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Confirmation</title>
    <meta http-equiv="refresh" content="3;url=<%= nextPage %>">
</head>
<body>
<h1><%= message %></h1>
    <p>You will be redirected shortly</p>

</body>
</html>