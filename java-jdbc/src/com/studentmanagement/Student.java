package com.studentmanagement;

public class Student {

    // Student details
    private int rollNumber;
    private String name;

    // Marks in five subjects
    private int javaMarks;
    private int pythonMarks;
    private int sqlMarks;
    private int htmlMarks;
    private int cssMarks;

    // Result is unverified by default
    private boolean verified = false;

    // Constructor
    public Student(int rollNumber, String name,
                   int javaMarks, int pythonMarks,
                   int sqlMarks, int htmlMarks, int cssMarks) {

        this.rollNumber = rollNumber;
        this.name = name;
        this.javaMarks = javaMarks;
        this.pythonMarks = pythonMarks;
        this.sqlMarks = sqlMarks;
        this.htmlMarks = htmlMarks;
        this.cssMarks = cssMarks;
    }

    // Return the student's name
    public String getName() {
        return name;
    }

    // Return the student's roll number
    public int getRollNumber() {
        return rollNumber;
    }

    // Calculate total marks out of 500
    public int calculateTotal() {
        return javaMarks + pythonMarks + sqlMarks
                + htmlMarks + cssMarks;
    }

    // Calculate percentage
    public double calculatePercentage() {
        return (calculateTotal() / 500.0) * 100;
    }

    // Student must score at least 40 in every subject
    public boolean isPassed() {
        return javaMarks >= 40
                && pythonMarks >= 40
                && sqlMarks >= 40
                && htmlMarks >= 40
                && cssMarks >= 40;
    }

    // Calculate grade
    public String calculateGrade() {

        if (!isPassed()) {
            return "F";
        }

        double percentage = calculatePercentage();

        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 50) {
            return "D";
        } else {
            return "E";
        }
    }

    // Update SQL marks and reset verification
    public void updateSqlMarks(int sqlMarks) {
        this.sqlMarks = sqlMarks;
        this.verified = false;
    }

    // Verify the student's result
    public void verifyResult() {
        this.verified = true;
    }

    // Check whether the result is verified
    public boolean isVerified() {
        return verified;
    }

    // Display complete student details
    public void displayStudent() {

        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + name);
        System.out.println("Java Marks: " + javaMarks);
        System.out.println("Python Marks: " + pythonMarks);
        System.out.println("SQL Marks: " + sqlMarks);
        System.out.println("HTML Marks: " + htmlMarks);
        System.out.println("CSS Marks: " + cssMarks);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.println("Percentage: " + calculatePercentage());
        System.out.println("Grade: " + calculateGrade());

        if (isPassed()) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        System.out.println("Verified: " + verified);
        System.out.println("------------------------");
    }
}