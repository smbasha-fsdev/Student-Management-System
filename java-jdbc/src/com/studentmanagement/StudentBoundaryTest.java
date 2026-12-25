package com.studentmanagement;

import java.sql.SQLException;

public class StudentBoundaryTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        try {

            // Insert a temporary student
            dao.insertStudent(
                    903, "Boundary Student",
                    80, 80, 50, 80, 80
            );

            // Verify before testing the update
            dao.verifyStudent(903);

            // Test the minimum valid mark
            System.out.println("\n===== TEST 1: 0 =====");
            dao.updateSqlMarks(903, 0);

        } catch (SQLException e) {

            System.out.println("Error testing boundary marks.");
            e.printStackTrace();
        }
    }
}