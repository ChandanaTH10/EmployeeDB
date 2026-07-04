<%@page import="java.util.List"%>
<%@page import="com.mvc.ems.model.Employee"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%List<Employee> empL=(List) request.getAttribute("employeeList"); %>

<h1>All Employees Details</h1>
<table border="">
<tr>
<th>Id</th>
<th>Name</th>
<th>Email</th>
<th>Desc</th>
<th>Salary</th>
<th>Update</th>
<th>Delete</th>
</tr>

<%for(Employee e:empL){ %>
<tr>
<td><%=e.getId()%></td>
<td><%=e.getName()%></td>
<td><%=e.getEmail()%></td>
<td><%=e.getDesc()%></td>
<td><%=e.getSalary()%></td>
<td><a href="find-by-id?id=<%=e.getId()%>">UPDATE</a></td>
</tr>

<%} %>

</table>
<h2><a href="index.jsp">Go Back to DashBoard</a></h2>

</body>
</html>