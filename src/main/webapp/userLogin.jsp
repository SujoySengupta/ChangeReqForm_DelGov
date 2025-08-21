<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="CSS Files/login_css.css">
</head>
<body>
<div class = "header">
	<h1>DELHI GOVERNMENT</h1>
	<h3>LOGIN PAGE</h3>
	

</div>
<br>
<h1>User Login Form</h1>
<form action="login" method="post">
Username<input type="text" name="username" ><br>
Password<input type="password" name="password" ><br>
<input type="submit" name="submit">

</form>
<br>
<button onclick="window.location.href='newUser.jsp'">New User?</button>


</body>
</html>