<%@ page import="java.util.*, com.wipro.appointment.bean.AppointmentBean" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Appointments</title>
</head>
<body><%@ page import="java.util.*,com.wipro.appointment.bean.AppointmentBean" %>

<%
List<AppointmentBean> list = (List<AppointmentBean>) request.getAttribute("list");
%>

<h2>All Appointments</h2>

<table border="1">
<tr>
<th>ID</th><th>Name</th><th>Service</th><th>Date</th><th>Time</th><th>Remarks</th>
</tr>
<% for(AppointmentBean b : list){ %>
<tr>
<td><%=b.getRecordId()%></td>
<td><%=b.getClientName()%></td>
<td><%=b.getService()%></td>
<td><%=b.getAppointmentDate()%></td>
<td><%=b.getAppointmentTime()%></td>
<td><%=b.getRemarks()%></td>
</tr>
<% } %>
</table>
</body>
</html>
