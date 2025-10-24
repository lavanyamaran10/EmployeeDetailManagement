<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% String name = request.getParameter("ename"); %>
<% String designation = request.getParameter("designation"); %>
<% int salary =Integer.parseInt(request.getParameter("salary")); %>
</body>
</html>