package com.studentmanagement;

import java.sql.SQLException;

public class StudentDisplayAllTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        try {

            System.out.println("===== ALL STUDENT RECORDS =====");

            dao.displayAllStudents();

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }
}