package com.studentmanagement;

import java.sql.SQLException;

public class StudentMarksUpdateTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        try {

            // Update SQL marks and reset verification
            dao.updateSqlMarks(902, 75);

        } catch (SQLException e) {

            System.out.println("Error updating SQL marks.");
            e.printStackTrace();

        }
    }
}