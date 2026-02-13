<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Appointment</title>
</head><body>
<form action="MainServlet" method="post">
<input type="hidden" name="operation" value="viewRecord">
Client Name: <input type="text" name="clientName"><br><br/>
Date: <input type="text" name="appointmentDate" placeholder="dd-MM-yyyy"><br><br/>
<input type="submit" value="View">
</form>
</body>
</html>

