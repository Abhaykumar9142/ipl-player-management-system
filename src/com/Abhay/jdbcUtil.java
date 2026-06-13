package com.Abhay;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcUtil {

   static{
       //Load and Register the Class
       try {
           Class.forName("com.mysql.cj.jdbc.Driver");
       } catch (ClassNotFoundException e) {
         e.printStackTrace();
       }
   }
    public static Connection getConnection() throws SQLException {
    //Connection
        String url="jdbc:mysql://localhost:000/ipl";
        String username="root";
        String password="your_password";
        return DriverManager.getConnection(url,username,password);
    }
    public static void closeConnection(Connection con, Statement stmt) throws SQLException {
       if(stmt!=null)stmt.close();
       if(con!=null)con.close();
    }

}
