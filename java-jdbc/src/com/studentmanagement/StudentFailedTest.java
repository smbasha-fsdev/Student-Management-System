package com.studentmanagement;

import java.sql.SQLException;

public class StudentFailedTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        try {

            // Insert a student who failed in SQL
            dao.insertStudent(
                902,
                "Failed Student",
                95,
                90,
                39,
                85,
                80
            );

            // Verify the student's result
            dao.verifyStudent(902);

        } catch (SQLException e) {

            System.out.println("Error testing failed student.");
            e.printStackTrace();

        }
    }
}