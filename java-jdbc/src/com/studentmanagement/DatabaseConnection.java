package com.studentmanagement;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {

    public static Connection getConnection() throws SQLException {

        // Create a Properties object
        Properties properties = new Properties();

        // Open and load the local configuration file
        try (FileInputStream file =
                new FileInputStream("db.properties")) {

            properties.load(file);

        } catch (IOException e) {

            throw new SQLException(
                    "Unable to read db.properties", e);
        }

        // Read database credentials from the file
        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");

        // Establish and return the database connection
        return DriverManager.getConnection(url, username, password);
    }
}