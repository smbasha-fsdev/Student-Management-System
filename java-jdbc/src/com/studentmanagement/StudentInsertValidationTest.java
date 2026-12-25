package com.studentmanagement;

import java.sql.SQLException;

public class StudentInsertValidationTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        try {

            // Test 1: Java marks below 0
            System.out.println("===== TEST 1: JAVA = -1 =====");

            dao.insertStudent(
                    904, "Invalid Java Student",
                    -1, 80, 80, 80, 80
            );

            // Test 2: CSS marks above 100
            System.out.println("\n===== TEST 2: CSS = 101 =====");

            dao.insertStudent(
                    905, "Invalid CSS Student",
                    80, 80, 80, 80, 101
            );

        } catch (SQLException e) {

            System.out.println("Error testing student insertion.");
            e.printStackTrace();
        }
    }
}