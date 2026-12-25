package com.studentmanagement;

import java.sql.SQLException;

public class StudentVerificationTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        try {

            // Verify the student using roll number
        	dao.verifyStudent(902);

        } catch (SQLException e) {

            System.out.println("Error verifying student.");
            e.printStackTrace();

        }
    }
}