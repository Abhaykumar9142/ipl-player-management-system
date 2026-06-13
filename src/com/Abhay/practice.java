package com.Abhay;
import java.sql.*;

import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class practice {
public static void main(String[] args) {

    Connection con = null;
    Statement stmt = null;
    PreparedStatement pstmt = null;

    //Connection
    try {
        con = jdbcUtil.getConnection();


    //Create Statement
        stmt = con.createStatement();
        //Query statement
//    String query = "INSERT INTO  student(id, name, age) VALUES (?,?,?)";
//        String query="update student set name='vaibhav' where name='Vaibhav Suryavanshi' ";
//        String query="DELETE from student where id=7";
        String query="select * from student";

//    pstmt=con.prepareStatement(query);
    Scanner sc=new Scanner(System.in);
//        System.out.println("Enter your Id number:");
//        int id=sc.nextInt();
//
//        sc.nextLine();
//        System.out.println("Enter your name:");
//        String name=sc.nextLine();
//
//        System.out.println("Enter your age:");
//        int age=sc.nextInt();
//
//        pstmt.setInt(1,id);
//        pstmt.setString(2,name);
//        pstmt.setInt(3,age);

        //Process the result

       ResultSet rs =stmt.executeQuery(query);
       while(rs.next()){
           System.out.println(rs.getInt(1)+" "+rs.getString(2));
       }

//        if(rowAffected==0){
//            System.out.println("Unable to update");
//        }else{
//            System.out.println("Updated Successfully");
//        }





    }catch (SQLException e) {
        e.printStackTrace();
    }

finally {
        try{
        jdbcUtil.closeConnection(con,stmt);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



}

}





