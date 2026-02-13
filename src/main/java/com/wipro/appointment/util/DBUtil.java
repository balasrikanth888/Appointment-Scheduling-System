package com.wipro.appointment.util;
import java.sql.Connection;
import java.sql.DriverManager;
public class DBUtil {
    public static Connection getDBConnection() {
        Connection con = null;
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            String url = "jdbc:oracle:thin:@localhost:1521:xe";
            String username = "system";
            String password = "root";
            con = DriverManager.getConnection(url, username, password);
            System.out.println("Oracle Connection Successful");
        } 
        catch (Exception e) 
        {
            System.out.println("Database connection failed:");
            e.printStackTrace();
        }
        return con;
    }
}
