package com.studentmanagement;

import java.sql.SQLException;

public class StudentInsertBoundaryTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        try {

            System.out.println("===== INSERT BOUNDARY TEST =====");

            dao.insertStudent(
                    906, "Boundary Student",
                    0, 100, 80, 75, 90
            );

        } catch (SQLException e) {

            System.out.println("Error testing student insertion.");
            e.printStackTrace();
        }
    }
}