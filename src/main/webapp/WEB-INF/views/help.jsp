<%@page import="java.time.LocalDateTime"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page isELIgnored="false"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Help page</title>
</head>
<body>

	<h1>This is help page :</h1>
	<h2>called by Help controller :</h2>


	<%-- <%
	String name = (String) request.getAttribute("name");
	LocalDateTime time = (LocalDateTime) request.getAttribute("date");
	%> --%>
	<h3>
		my name is : ${name }
		<%-- <%=name%> --%>
		<br> Time now
		<%-- <%=time.toString() %> --%>
		${date } <br> My mobile no is : ${mobile }
	</h3>
	<hr>
	<h2>
		Friend List

		<c:forEach var="item" items="${friends }">
			<h6>${item }</h6>
			<%-- <c:out value="${item }"></c:out> --%>
		</c:forEach>

	</h2>

</body>
</html>