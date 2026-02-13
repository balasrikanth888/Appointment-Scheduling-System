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
Client Name: <input type="text" name="clientName"><br><br/>
Service: <input type="text" name="service"><br><br/>
Date: <input type="text" name="appointmentDate" placeholder="dd-MM-yyyy"><br><br/>
Time: <input type="text" name="time" placeholder="HH:MM"><br><br/>
Remarks: <input type="text" name="remarks"><br><br/>
<input type="submit" value="Add">
</form>
</body>
</html>