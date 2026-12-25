package com.studentmanagement;

import java.sql.SQLException;

public class StudentInsertTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        try {

            // Insert a new student into the database
            dao.insertStudent(
                901,
                "Test Student",
                90,
                90,
                90,
                90,
                87
            );

        } catch (SQLException e) {

            System.out.println("Error inserting student.");
            e.printStackTrace();

        }
    }
}