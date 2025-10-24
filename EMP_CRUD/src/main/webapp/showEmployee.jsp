<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ page import="java.util.ArrayList, com.employee.Employee " %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee List</title>
<style>
    /* General container for the cards */
    .container {
        display: flex;
        flex-wrap: wrap;
        justify-content: center;
        gap: 20px;
    }

    /* Styling for each card */
    .card {
        background-color: #f9f9f9;
        border: 1px solid #ccc;
        border-radius: 10px;
        padding: 20px;
        width: 300px;
        box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
        text-align: center;
    }

    /* Ensures the cards are aligned centrally in rows of 3 */
    .row {
        display: flex;
        justify-content: center;
        width: 100%;
        margin-bottom: 20px;
    }

    h1 {
        text-align: center;
    }

    /* Button styling for the "ADD EMPLOYEE" */
    .button {
        display: inline-block;
        padding: 10px 20px;
        background-color: #4CAF50;
        color: white;
        text-align: center;
        text-decoration: none;
        font-size: 16px;
        border-radius: 5px;
        border: none;
        cursor: pointer;
        transition: background-color 0.3s ease;
        margin: 20px auto;
        display: block; /* Center the button horizontally */
        width: fit-content;
    }

    /* Hover effect for the button */
    .button:hover {
        background-color: #45a049;
    }

    /* Adjust the container to add extra space between rows and wrap neatly */
    @media (min-width: 768px) {
        .row {
            justify-content: space-around;
        }
    }
</style>
</head>
<body>

<h1>Employee List</h1>

<!-- ADD EMPLOYEE button styled as a button -->
<a href="addEmployee.jsp" class="button">ADD EMPLOYEE</a>

<div class="container">
    <%! ArrayList<Employee> empList; %>
    <%
        empList = (ArrayList<Employee>) session.getAttribute("empList");
        int count = 0;
        for(Employee e : empList) {
            if(count % 3 == 0) { // Start a new row for every 3 cards
    %>
            <div class="row">
    <% 
            }
    %>
                <div class="card">
                    <h2><%= e.getEname() %></h2>
                    <p><strong>ID:</strong> <%out.println(e.getId()); %></p>
                    <p><strong>Designation:</strong> <%out.println(e.getDesignation()); %></p>
                    <p><strong>Salary:</strong> <%out.println(e.getSalary()); %></p>
                    <a href="EditEmp?id=<%=e.getId() %>" class="button">Edit</a>
                    <a href="DeleteEmp?id=<%=e.getId() %>" class="button">Delete</a>
                </div>
    <%
            count++;
            if(count % 3 == 0) { // Close the row after every 3 cards
    %>
            </div>
    <% 
            }
        }

        // If there are leftover cards that don't complete a row, close the last row
        if(count % 3 != 0) {
    %>
        </div>
    <% 
        }
    %>
</div>

</body>
</html>
