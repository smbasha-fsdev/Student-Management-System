package com.studentmanagement;

import java.sql.SQLException;

public class StudentMaximumBoundaryTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        try {

            // Test the maximum valid SQL mark
            System.out.println("===== TEST 2: 100 =====");

            dao.updateSqlMarks(903, 100);

        } catch (SQLException e) {

            System.out.println("Error testing maximum marks.");
            e.printStackTrace();
        }
    }
}