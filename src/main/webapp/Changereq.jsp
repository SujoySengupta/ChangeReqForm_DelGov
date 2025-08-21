<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Change Request Form</title>
<link rel="stylesheet" type="text/css" href="/ChangeReqForm_DelGov/CSS Files/projChange_style.css">

</head>
<body>
<div class = "header">
	<h1>DELHI GOVERNMENT</h1>
	<h3>CHANGE REQUEST FORM</h3>
	

<button onclick='window.location.href="UserHomePage.jsp"'>Go to Home Page</button>
</div>
<br>
<form action="submitRequest" method = "post">
<h1>Identification section</h1><br>
Project name: <input type = "text" name = "projName"><br>
Date of request: <input type = "date" name = "dateReq"><br>
<br>

<h1>Change Details</h1><br>
Description of change: <input type = "text" name = "description"><br>
Reason for change: <input type = "text" name = "reason"><br>
Impact analysis<input type = "text" name = "impactAna"><br>
<br>

<h1>Technical Considerations</h1><br>
Technical details: <input type = "text" name = "techDetail"><br>
Resources required: <input type = "text" name = "resReq"><br>
<input type = "submit" name = "submit">





</form>

<form action="pdfupload" method="post" enctype="multipart/form-data">

<div class = "pdfSubmit">
	<h2>Click the button below to upload your file</h2>
	<h3>NOTE: the file should be smaller than 16MB</h3>
	<input type="file" name="pdfFile" accept="application/pdf" required>
	<br>
	<br>
	<input type="submit" value="Upload">

</div>
</form>

</body>
</html>