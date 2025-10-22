<%@page import= "java.sql.ResultSet" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file= "menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>List Registrations</title>

<style>
    /* Page overall styling */
    body {
        font-family: Arial, sans-serif;
        background-color: #f5f7fa;
        margin: 0;
        padding: 20px;
    }

    h2 {
        text-align: center;
        margin-bottom: 20px;
        color: #333;
    }

    /* Table styling */
    table {
        width: 80%;
        margin: 0 auto;
        border-collapse: collapse;
        background-color: #fff;
        box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    }

    th, td {
        padding: 12px 15px;
        text-align: left;
        border-bottom: 1px solid #ddd;
    }

    th {
        background-color: #007bff;
        color: white;
        text-transform: uppercase;
        font-size: 14px;
        letter-spacing: 0.5px;
    }

    tr:hover {
        background-color: #f1f1f1;
    }

    /* Responsive table */
    @media (max-width: 768px) {
        table {
            width: 100%;
        }
        th, td {
            padding: 10px;
            font-size: 14px;
        }
    }
</style>

</head>
<body>

<h2>All Registrations</h2>

<table>
    <tr>
        <th>Id</th>
        <th>Name</th>
        <th>Course</th>
        <th>Email</th>
        <th>Mobile</th>
        <th>Delete</th>
    </tr>

<%
ResultSet result = (ResultSet)request.getAttribute("res");
while(result.next()) {
%>
    <tr>
        <td><%=result.getInt(1) %></td>
        <td><%=result.getString(2) %></td>
        <td><%=result.getString(3) %></td>
        <td><%=result.getString(4) %></td>
        <td><%=result.getString(5) %></td>
        <td><a href="deleteReg?id=<%=result.getInt(1)%>">delete</a>
    </tr>
<%
}
%>
</table>

</body>
</html>
