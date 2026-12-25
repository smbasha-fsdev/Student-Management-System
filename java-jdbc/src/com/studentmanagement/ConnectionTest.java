package com.studentmanagement;

import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionTest {

    public static void main(String[] args) {

        // Open the connection and close it automatically after the test
        try (Connection con = DatabaseConnection.getConnection()) {

            System.out.println("MySQL connection successful");

        } catch (SQLException e) {

            // Display the error if the connection fails
            System.out.println("MySQL connection failed");
            System.out.println(e.getMessage());
        }
    }
}