package com.studentmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class StudentDAO {

    // Insert a new student into the database

    public void insertStudent(int rollNumber, String name,
                              int javaMarks, int pythonMarks,
                              int sqlMarks, int htmlMarks,
                              int cssMarks) throws SQLException {

        // Validate marks for all five subjects

        if (javaMarks < 0 || javaMarks > 100
                || pythonMarks < 0 || pythonMarks > 100
                || sqlMarks < 0 || sqlMarks > 100
                || htmlMarks < 0 || htmlMarks > 100
                || cssMarks < 0 || cssMarks > 100) {

            System.out.println("Invalid student marks.");
            System.out.println("All marks must be between 0 and 100.");

            return;
        }

        String sql = "INSERT INTO students "
                   + "(roll_number, student_name, java_marks, "
                   + "python_marks, sql_marks, html_marks, "
                   + "css_marks, verified) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, rollNumber);
            ps.setString(2, name);
            ps.setInt(3, javaMarks);
            ps.setInt(4, pythonMarks);
            ps.setInt(5, sqlMarks);
            ps.setInt(6, htmlMarks);
            ps.setInt(7, cssMarks);

            // New student results are unverified

            ps.setBoolean(8, false);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student inserted successfully.");
            }
        }
    }

    // Retrieve verified students who passed all five subjects

    public ArrayList getVerifiedPassedStudents()
            throws SQLException {

        ArrayList students = new ArrayList();

        String sql = "SELECT * FROM students "
                   + "WHERE verified = TRUE "
                   + "AND java_marks >= 40 "
                   + "AND python_marks >= 40 "
                   + "AND sql_marks >= 40 "
                   + "AND html_marks >= 40 "
                   + "AND css_marks >= 40";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student student = new Student(
                        rs.getInt("roll_number"),
                        rs.getString("student_name"),
                        rs.getInt("java_marks"),
                        rs.getInt("python_marks"),
                        rs.getInt("sql_marks"),
                        rs.getInt("html_marks"),
                        rs.getInt("css_marks")
                );

                student.verifyResult();

                students.add(student);
            }
        }

        return students;
    }

    // Verify a student's result by roll number

    public void verifyStudent(int rollNumber)
            throws SQLException {

        String sql = "UPDATE students SET verified = ? "
                   + "WHERE roll_number = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, true);
            ps.setInt(2, rollNumber);

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {

                System.out.println("Student verified successfully.");

            } else {

                System.out.println("Student not found.");
            }
        }
    }

    // Update SQL marks and reset teacher verification

    public void updateSqlMarks(int rollNumber, int sqlMarks)
            throws SQLException {

        if (sqlMarks < 0 || sqlMarks > 100) {

            System.out.println("Invalid SQL marks.");
            System.out.println("Marks must be between 0 and 100.");

            return;
        }

        String sql = "UPDATE students "
                   + "SET sql_marks = ?, verified = ? "
                   + "WHERE roll_number = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sqlMarks);
            ps.setBoolean(2, false);
            ps.setInt(3, rollNumber);

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {

                System.out.println("SQL marks updated successfully.");
                System.out.println("Teacher verification reset.");

            } else {

                System.out.println("Student not found.");
            }
        }
    }

    // Delete a student by roll number

    public void deleteStudent(int rollNumber)
            throws SQLException {

        String sql = "DELETE FROM students "
                   + "WHERE roll_number = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, rollNumber);

            int rowsDeleted = ps.executeUpdate();

            if (rowsDeleted > 0) {

                System.out.println("Student deleted successfully.");

            } else {

                System.out.println("Student not found.");
            }
        }
    }

    // Search for a student by roll number

    public void searchStudent(int rollNumber)
            throws SQLException {

        String sql = "SELECT * FROM students "
                   + "WHERE roll_number = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, rollNumber);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("===== STUDENT DETAILS =====");

                    System.out.println("Roll Number: "
                            + rs.getInt("roll_number"));

                    System.out.println("Student Name: "
                            + rs.getString("student_name"));

                    System.out.println("Java Marks: "
                            + rs.getInt("java_marks"));

                    System.out.println("Python Marks: "
                            + rs.getInt("python_marks"));

                    System.out.println("SQL Marks: "
                            + rs.getInt("sql_marks"));

                    System.out.println("HTML Marks: "
                            + rs.getInt("html_marks"));

                    System.out.println("CSS Marks: "
                            + rs.getInt("css_marks"));

                    System.out.println("Teacher Verified: "
                            + rs.getBoolean("verified"));

                } else {

                    System.out.println("Student not found.");
                }
            }
        }
    }

    // Display all student records

    public void displayAllStudents()
            throws SQLException {

        String sql = "SELECT * FROM students "
                   + "ORDER BY roll_number";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int studentCount = 0;

            while (rs.next()) {

                studentCount++;

                System.out.println("\n===== STUDENT "
                        + studentCount + " =====");

                System.out.println("Roll Number: "
                        + rs.getInt("roll_number"));

                System.out.println("Student Name: "
                        + rs.getString("student_name"));

                System.out.println("Java Marks: "
                        + rs.getInt("java_marks"));

                System.out.println("Python Marks: "
                        + rs.getInt("python_marks"));

                System.out.println("SQL Marks: "
                        + rs.getInt("sql_marks"));

                System.out.println("HTML Marks: "
                        + rs.getInt("html_marks"));

                System.out.println("CSS Marks: "
                        + rs.getInt("css_marks"));

                System.out.println("Teacher Verified: "
                        + rs.getBoolean("verified"));
            }

            if (studentCount == 0) {

                System.out.println("No student records found.");

            } else {

                System.out.println("\nTotal Students: "
                        + studentCount);
            }
        }
    }
}