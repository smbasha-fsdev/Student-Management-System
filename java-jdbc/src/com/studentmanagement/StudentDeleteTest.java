package com.studentmanagement;

import java.sql.SQLException;

public class StudentDeleteTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        try {

            System.out.println("===== INSERT TEMPORARY STUDENT =====");

            dao.insertStudent(
                    907, "Delete Test Student",
                    85, 90, 80, 75, 95
            );

            System.out.println("\n===== DELETE EXISTING STUDENT =====");

            dao.deleteStudent(907);

            System.out.println("\n===== DELETE NON-EXISTING STUDENT =====");

            dao.deleteStudent(907);

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }
}