// Exercise 40: StudentDAO
// Module: Module 3 - Core Java
// Description: Demonstrates insert and update operations using PreparedStatement.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class StudentDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/community_portal";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";

    public void insertStudent(int id, String name) {
        String sql = "INSERT INTO students (student_id, student_name) VALUES (?, ?)";
        executeUpdate(sql, id, name);
    }

    public void updateStudent(int id, String name) {
        String sql = "UPDATE students SET student_name = ? WHERE student_id = ?";
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setInt(2, id);
            statement.executeUpdate();
        } catch (Exception exception) {
            System.out.println("Update failed: " + exception.getMessage());
        }
    }

    private void executeUpdate(String sql, int id, String name) {
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.setString(2, name);
            statement.executeUpdate();
        } catch (Exception exception) {
            System.out.println("Insert failed: " + exception.getMessage());
        }
    }
}