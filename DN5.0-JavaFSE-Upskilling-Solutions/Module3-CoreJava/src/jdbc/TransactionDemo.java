// Exercise 41: TransactionDemo
// Module: Module 3 - Core Java
// Description: Performs a transfer inside a JDBC transaction with commit and rollback.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class TransactionDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/community_portal";
        String username = "root";
        String password = "password";

        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            connection.setAutoCommit(false);
            try (PreparedStatement debit = connection.prepareStatement("UPDATE accounts SET balance = balance - ? WHERE account_id = ?");
                 PreparedStatement credit = connection.prepareStatement("UPDATE accounts SET balance = balance + ? WHERE account_id = ?")) {
                debit.setDouble(1, 100.0);
                debit.setInt(2, 1);
                debit.executeUpdate();

                credit.setDouble(1, 100.0);
                credit.setInt(2, 2);
                credit.executeUpdate();

                connection.commit();
            } catch (Exception exception) {
                connection.rollback();
                System.out.println("Transaction rolled back: " + exception.getMessage());
            }
        } catch (Exception exception) {
            System.out.println("Transaction setup failed: " + exception.getMessage());
        }
    }
}