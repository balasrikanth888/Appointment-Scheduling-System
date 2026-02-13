package com.wipro.appointment.servlets;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.wipro.appointment.bean.AppointmentBean;
import com.wipro.appointment.service.Administrator;
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
    Administrator admin = new Administrator();
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String operation = request.getParameter("operation");
        if(operation.equals("newRecord")){
            AppointmentBean bean = new AppointmentBean();
            try{
                bean.setClientName(request.getParameter("clientName"));
                bean.setService(request.getParameter("service"));
                bean.setAppointmentTime(request.getParameter("appointmentTime"));
                bean.setRemarks(request.getParameter("remarks"));
                Date date = new SimpleDateFormat("dd-MM-yyyy").parse(request.getParameter("appointmentDate"));
                bean.setAppointmentDate(date);
                String result = admin.addRecord(bean);
                if(result.equals("FAIL"))
                    response.sendRedirect("error.html");
                else
                    response.sendRedirect("success.html");
            }catch(Exception e){
                response.sendRedirect("error.html");
            }
        }
        else if(operation.equals("viewRecord")){
            try{
                String name = request.getParameter("clientName");
                Date date = new SimpleDateFormat("dd-MM-yyyy").parse(request.getParameter("appointmentDate"));
                AppointmentBean bean = admin.viewRecord(name, date);
                if(bean == null){
                    response.sendRedirect("error.html");
                }else{
                    request.setAttribute("bean", bean);
                    request.getRequestDispatcher("displayAppointment.jsp")
                           .forward(request, response);
                }
            }catch(Exception e){
                response.sendRedirect("error.html");
            }
        }
        else if(operation.equals("viewAllRecords")){
            List<AppointmentBean> list = admin.viewAllRecords();
            if(list == null || list.isEmpty()){
                response.sendRedirect("error.html");
            }else{
                request.setAttribute("list", list);
                request.getRequestDispatcher("displayAllAppointments.jsp")
                       .forward(request, response);
            }
        }
    }
}