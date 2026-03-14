package com.javatpoint;
import java.sql.*;

public class ConProvider {

    public static Connection getConnection(){
        Connection con = null;
        try{
            // MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // MySQL connection URL
            // Format: jdbc:mysql://hostname:port/databaseName
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/companymailer", 
                "root", 
                "database"
            );
            
        } catch(Exception e) {
            System.out.println("Database connection error: " + e.getMessage());
            e.printStackTrace();
        }
        return con;
    }
}