<%@ page import="com.wipro.appointment.bean.AppointmentBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Appointment</title>
</head>
<body>
<%@ page import="com.wipro.appointment.bean.AppointmentBean" %>
<%
AppointmentBean bean = (AppointmentBean) request.getAttribute("bean");
%>
<h2>Appointment Details</h2>
<% if(bean!=null){ %>
Record ID: <%=bean.getRecordId()%><br>
Client Name: <%=bean.getClientName()%><br>
Service: <%=bean.getService()%><br>
Date: <%=bean.getAppointmentDate()%><br>
Time: <%=bean.getAppointmentTime()%><br>
Remarks: <%=bean.getRemarks()%>
<% } else { %>
No matching record found!
<% } %>
</body>
</html>
