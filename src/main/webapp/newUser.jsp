<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en-IN">
<head>
<meta charset="UTF-8">

<title>Insert title here</title>
<link rel="stylesheet" href="/ChangeReqForm_DelGov/CSS Files/login_css.css">

</head>
<body>
<div class = "header">
	<h1>DELHI GOVERNMENT</h1>
	<h3>SIGN UP PAGE</h3>
</div>
<br>
<form action="register" method="post">


Username: <input type="text" name="user" ><br>
Password: <input type="password" name="pass" ><br>
Retype Password: <input type = "password" name = "repass"><br>
Email address: <input type = "text" name = "emailAdd"><br>
<input type="submit" name="submit">

</Form>
<br>
<button onclick="window.location.href='userLogin.jsp'">Already a user?</button>


</body>
</html>