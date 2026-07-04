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

<%Employee employee=(Employee)request.getAttribute("employeeObject") ;%>

<form action="update">
<input type="number" value="<%=employee.getId()%>" name="id" readonly="readonly"/><br>
<input type="text" value="<%=employee.getName()%>" name="name" /><br>
<input type="email" value="<%=employee.getEmail()%>" name="email" /><br>
<input type="text" value="<%=employee.getDesc()%>" name="desc" /><br>
<input type="number" value="<%=employee.getSalary()%>" name="salary" /><br>
<input type="submit" value="Update-Employee"/>
</form>

</body>
</html>