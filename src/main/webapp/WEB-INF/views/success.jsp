<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Success page</title>
</head>
<body>


	<h1>User validation successfully done....!!!</h1>
	<h3 style="color: green">${msg }</h3>

	<%-- <h2>User email : ${email }</h2>
	<h2>User name : ${username }</h2>
	<h2>User password : ${password }</h2>
 --%>

	<h2>User email : ${user.email }</h2>
	<h2>User name : ${user.userName }</h2>
	<h2>User password : ${user.password }</h2>

</body>
</html>