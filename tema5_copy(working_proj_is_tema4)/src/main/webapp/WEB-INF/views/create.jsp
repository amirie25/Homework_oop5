<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page session="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Create Pat</h2>

	<form:form method="post" action="create" modelAttribute="obj">
	
	Material
	<br>
	<form:input path="material"/>
	
	<br>
	Type
	<br>
	
	<form:input path="type"/>
	
	<br>
	<input type="submit" value="Save"/>
	
	</form:form>
</body>
</html>