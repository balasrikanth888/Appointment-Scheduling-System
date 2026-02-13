<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet" method="post">
<input type="hidden" name="operation" value="newRecord">
Client Name: <input type="text" name="clientName"><br>
Service: <input type="text" name="service"><br>
Date: <input type="text" name="appointmentDate"><br>
Time: <input type="text" name="time"><br>
Remarks: <input type="text" name="remarks"><br>
<input type="submit" value="Add">
</form>
</body>
</html>