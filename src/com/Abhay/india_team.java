package com.Abhay;
import java.sql.*;
import java.util.Scanner;

public class india_team {
    public static void main(String[] args) {
        Connection conn=null;
        Statement stmt=null;
        PreparedStatement pstmt=null;
    try {
        conn = jdbcUtil.getConnection();
        stmt = conn.createStatement();
        Scanner sc = new Scanner(System.in);
//        System.out.println("enter the jersey number: ");
//        int jersey=sc.nextInt();
        while (true) {
            System.out.println("Menu");

            System.out.println("1. ADD PLAYERS");
            System.out.println("2. UPDATE PLAYERS");
            System.out.println("3. DELETE PLAYERS");
            System.out.println("4. SHOW THE TEAM");
            System.out.println("5. SHOW ALL PLAYERS");
            System.out.println("6. EXIT");

            int choice = sc.nextInt();
            sc.nextLine();

            String createQuery = "CREATE TABLE IF NOT EXISTS players ( id INT PRIMARY KEY,name VARCHAR(40) not NULL,team VARCHAR(40) not NULL)";
            int create = stmt.executeUpdate(createQuery);
            if (create != 0) {
                System.out.println("Players table  created");
            }
            switch (choice) {
                case 1:
                    String choice1 = "";
                    do {
                        String insertQuery = "INSERT INTO players (id,name,team) VALUES(?,?,?)";
                        pstmt = conn.prepareStatement(insertQuery);
                        System.out.println("Enter the player jersey number: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter the player name: ");
                        String name = sc.nextLine();

                        System.out.println("Enter the player team: ");
                        String team = sc.nextLine();

                        pstmt.setInt(1, id);
                        pstmt.setString(2, name);
                        pstmt.setString(3, team);


                        int insert = pstmt.executeUpdate();

                        if (insert == 0) {
                            System.out.println("players not added");
                        } else {
                            System.out.println("players added");
                        }
                        System.out.println("Want to add another player to the team ? (Y,N)");
                        choice1 = sc.nextLine();
                    } while (choice1.equalsIgnoreCase("Y"));
                    break;

                case 2:
                    System.out.println("Enter the jersey number you want to update:");
                    int updatedId = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter the player new team name:");
                    String updatedName = sc.nextLine();
                    String sql = "update players set team='" + updatedName + "' where id= " + updatedId;
                    int rows = stmt.executeUpdate(sql);
                    if (rows == 0) {
                        System.out.println("error in updation");
                    } else {
                        System.out.println("success in updation");
                    }
                    break;

                case 3:
                    System.out.println("Enter the jersey number you want to delete:");
                    int deletedId = sc.nextInt();
                    String deleteQuery = "delete from players where id=" + deletedId;
                    int delete = stmt.executeUpdate(deleteQuery);
                    if (delete == 0) {
                        System.out.println("error in deletion");
                    } else {
                        System.out.println("success in deletion");
                    }
                    break;

                case 4:
                    System.out.println("Enter the team name");
                    String teamName = sc.nextLine();
                    String showQuery = "select * from players where team='" + teamName + "'";
                    ResultSet rs = stmt.executeQuery(showQuery);
                    while (rs.next()) {
                        System.out.println(rs.getInt(1) + " " + rs.getString(2));
                    }
                    break;

                case 5:
                    String showAllQuery = "select * from players";
                    ResultSet rs1 = stmt.executeQuery(showAllQuery);
                    while (rs1.next()) {
                        System.out.println(rs1.getInt(1) + " " + rs1.getString(2) + " " + rs1.getString(3));
                    }
                    break;

                case 6:
                    jdbcUtil.closeConnection(conn, stmt);
                    System.out.println("Thank you !!");
                    return;

                default:
                    System.out.println("invalid choice");
            }

        }
    }
    catch(SQLException e){
    e.printStackTrace();
    }
    }
    }

