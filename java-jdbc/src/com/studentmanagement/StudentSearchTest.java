package com.studentmanagement;

import java.sql.SQLException;

public class StudentSearchTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        try {

            System.out.println("===== SEARCH BASHa =====");

            dao.searchStudent(101);

            System.out.println("\n===== SEARCH RAHUL =====");

            dao.searchStudent(104);

            System.out.println("\n===== SEARCH NON-EXISTING STUDENT =====");

            dao.searchStudent(999);

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }
}