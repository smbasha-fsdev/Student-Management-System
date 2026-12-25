package com.studentmanagement;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;

public class RankService {

    public void displayRankHolders() throws SQLException {

        StudentDAO dao = new StudentDAO();

        // Retrieve eligible students using raw ArrayList
        ArrayList students = dao.getVerifiedPassedStudents();

        if (students.isEmpty()) {
            System.out.println("No eligible students found.");
            return;
        }

        // Sort students by total marks in descending order
        for (int i = 0; i < students.size() - 1; i++) {

            for (int j = i + 1; j < students.size(); j++) {

                Student s1 = (Student) students.get(i);
                Student s2 = (Student) students.get(j);

                if (s1.calculateTotal() < s2.calculateTotal()) {

                    students.set(i, s2);
                    students.set(j, s1);
                }
            }
        }

        // StringBuffer stores the complete rank report
        StringBuffer report = new StringBuffer();

        report.append("===== STUDENT RANK HOLDERS =====\n\n");

        Iterator itr = students.iterator();

        int position = 0;
        int rank = 0;
        int previousTotal = -1;

        while (itr.hasNext()) {

            Student student = (Student) itr.next();

            int currentTotal = student.calculateTotal();

            position++;

            // Equal total marks receive the same rank
            if (currentTotal != previousTotal) {
                rank = position;
            }

            // String stores the student name
            String name = student.getName();

            // StringBuilder builds an individual student report
            StringBuilder studentReport = new StringBuilder();

            studentReport.append("Rank: ")
                         .append(rank).append("\n");

            studentReport.append("Roll Number: ")
                         .append(student.getRollNumber()).append("\n");

            studentReport.append("Student Name: ")
                         .append(name).append("\n");

            studentReport.append("Total Marks: ")
                         .append(currentTotal).append("/500\n");

            studentReport.append("Percentage: ")
                         .append(student.calculatePercentage())
                         .append("%\n");

            studentReport.append("Grade: ")
                         .append(student.calculateGrade()).append("\n");

            studentReport.append("------------------------\n\n");

            // Add individual report to the complete report
            report.append(studentReport.toString());

            previousTotal = currentTotal;
        }

        // Display the complete rank holders report
        System.out.println(report.toString());
    }
}