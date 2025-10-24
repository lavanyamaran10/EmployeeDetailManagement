<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import = "com.employee.Employee" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Employee Details</title>
<style>
    body {
        font-family: Arial, sans-serif;
        margin: 20px;
        background-color: #f9f9f9;
    }
    form {
        background-color: #fff;
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0px 4px 8px rgba(0, 0, 0, 0.1);
        width: 300px;
        margin: 0 auto;
    }
    input[type="text"], input[type="number"] {
        width: 100%;
        padding: 10px;
        margin: 8px 0;
        border: 1px solid #ccc;
        border-radius: 4px;
        box-sizing: border-box;
    }
    input[type="submit"] {
        background-color: #4CAF50;
        color: white;
        padding: 12px 20px;
        border: none;
        border-radius: 4px;
        cursor: pointer;
        width: 100%;
        font-size: 16px;
    }
    input[type="submit"]:hover {
        background-color: #45a049;
    }
    h1 {
        text-align: center;
        color: #333;
    }
</style>
</head>
<body>

<h1>Edit Employee Details</h1>
<form action="UpdateEmp">
<% 
    Employee e = (Employee) session.getAttribute("emp");
    if (e != null) {
%>
    Employee Name: <input type="text" name="ename" value="<%= e.getEname() %>" required><br>
    Employee Designation: <input type="text" name="designation" value="<%= e.getDesignation() %>" required><br>
    Employee Salary: <input type="number" name="salary" value="<%= e.getSalary() %>" required><br>
    <input type="submit" value="Edit Employee">
<% 
    } else { 
%>
    <p>No employee found to edit. Please try again.</p>
<% 
    } 
%>
</form>

</body>
</html>
