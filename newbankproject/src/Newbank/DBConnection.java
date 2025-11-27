package Newbank;


import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    // Database Connection
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish the connection
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/newbank",
                "root",
                "AjitW6102005."   // change this if your MySQL password is different
            );

        } catch (Exception e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
        return conn;
    }
}
