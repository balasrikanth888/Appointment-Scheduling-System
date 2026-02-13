package com.wipro.appointment.service;
import java.util.Date;
import java.util.List;
import com.wipro.appointment.bean.AppointmentBean;
import com.wipro.appointment.dao.AppointmentDAO;
public class Administrator {
    AppointmentDAO dao = new AppointmentDAO();
    public String addRecord(AppointmentBean bean){
        if(bean==null || bean.getClientName()==null)
            return "FAIL";
        String recordId = "APT" + System.currentTimeMillis();
        bean.setRecordId(recordId);
        return dao.createRecord(bean);
    }
    public AppointmentBean viewRecord(String clientName, Date date){
        return dao.fetchRecord(clientName, date);
    }
    public List<AppointmentBean> viewAllRecords(){
        return dao.fetchAllRecords();
    }
}
