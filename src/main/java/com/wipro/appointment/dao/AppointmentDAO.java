package com.wipro.appointment.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.wipro.appointment.bean.AppointmentBean;
import com.wipro.appointment.util.DBUtil;
public class AppointmentDAO {
    public String createRecord(AppointmentBean bean) {
        try {
            Connection con = DBUtil.getDBConnection();
            PreparedStatement ps = con.prepareStatement("INSERT INTO APPOINTMENT_TB (RECORDID, CLIENTNAME, SERVICE, APPOINTMENT_DATE, APPOINTMENT_TIME, REMARKS) VALUES (?,?,?,?,?,?)");
            ps.setString(1, bean.getRecordId());
            ps.setString(2, bean.getClientName());
            ps.setString(3, bean.getService());
            ps.setDate(4, new java.sql.Date(bean.getAppointmentDate().getTime()));
            ps.setString(5, bean.getAppointmentTime());
            ps.setString(6, bean.getRemarks());
            int i = ps.executeUpdate();
            if(i>0) return bean.getRecordId();
            else return "FAIL";
        } catch(Exception e){
            e.printStackTrace();
            return "FAIL";
        }
    }
    public AppointmentBean fetchRecord(String clientName, java.util.Date date){
        AppointmentBean bean = null;
        try{
            Connection con = DBUtil.getDBConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM APPOINTMENT_TB WHERE CLIENTNAME=? AND APPOINTMENT_DATE=?");
            ps.setString(1, clientName);
            ps.setDate(2, new java.sql.Date(date.getTime()));
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                bean = new AppointmentBean();
                bean.setRecordId(rs.getString("RECORDID"));
                bean.setClientName(rs.getString("CLIENTNAME"));
                bean.setService(rs.getString("SERVICE"));
                bean.setAppointmentDate(rs.getDate("APPOINTMENT_DATE"));
                bean.setAppointmentTime(rs.getString("APPOINTMENT_TIME"));
                bean.setRemarks(rs.getString("REMARKS"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return bean;
    }
    public List<AppointmentBean> fetchAllRecords(){
        List<AppointmentBean> list = new ArrayList<>();
        try{
            Connection con = DBUtil.getDBConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM APPOINTMENT_TB");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                AppointmentBean bean = new AppointmentBean();
                bean.setRecordId(rs.getString("RECORDID"));
                bean.setClientName(rs.getString("CLIENTNAME"));
                bean.setService(rs.getString("SERVICE"));
                bean.setAppointmentDate(rs.getDate("APPOINTMENT_DATE"));
                bean.setAppointmentTime(rs.getString("APPOINTMENT_TIME"));
                bean.setRemarks(rs.getString("REMARKS"));
                list.add(bean);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }
}