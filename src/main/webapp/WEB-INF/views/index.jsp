<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.List"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Home page</title>
</head>
<body>
	<h1>This is home page</h1>
	<h1>Called by Home controller</h1>
	<%
	//This is a calle scriplet tag

	String name = (String) request.getAttribute("name");
	int mobile = (Integer) request.getAttribute("mobile");
	List<String> friends=(List<String>)request.getAttribute("friends");
	%>
	<h2>
		Hiii i am
		<%=name%><br> My Mobile no is
		<%=mobile%><br> <br> My Friends are
		<%for(String s:friends)	{		         
			%>
		<br>
		
		<%out.println(s);} %>
	</h2>

</body>
</html>