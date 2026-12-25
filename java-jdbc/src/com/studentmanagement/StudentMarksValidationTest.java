package com.studentmanagement;

import java.sql.SQLException;

public class StudentMarksValidationTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        try {

            // Test marks below the minimum
            System.out.println("===== TEST 1: -1 =====");
            dao.updateSqlMarks(101, -1);

            // Test marks above the maximum
            System.out.println("\n===== TEST 2: 101 =====");
            dao.updateSqlMarks(101, 101);

        } catch (SQLException e) {

            System.out.println("Error testing SQL marks.");
            e.printStackTrace();

        }
    }
}