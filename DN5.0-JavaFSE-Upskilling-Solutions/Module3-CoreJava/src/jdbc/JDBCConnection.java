// Exercise 39: JDBCConnection
// Module: Module 3 - Core Java
// Description: Opens a MySQL connection and reads rows from a students table when available.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCConnection {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/community_portal";
        String username = "root";
        String password = "password";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT 1 AS sample_value")) {
            while (resultSet.next()) {
                System.out.println(resultSet.getInt("sample_value"));
            }
        } catch (Exception exception) {
            System.out.println("JDBC connection failed: " + exception.getMessage());
        }
    }
}