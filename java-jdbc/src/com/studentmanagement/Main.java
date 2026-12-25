package com.studentmanagement;

// Import the collection, iterator and keyboard input classes
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Create a Scanner to read keyboard input
        Scanner scanner = new Scanner(System.in);

        // Create a raw ArrayList to store student objects
        ArrayList students = new ArrayList();

        // Ask how many students to enter
        System.out.print("Enter number of students: ");
        int count = scanner.nextInt();

        // Repeat the input process for each student
        for (int i = 1; i <= count; i++) {

            // Display the current student number
            System.out.println("\n===== STUDENT " + i + " =====");

            // Read the roll number
            System.out.print("Enter roll number: ");
            int rollNumber = scanner.nextInt();

            // Clear the newline left by nextInt()
            scanner.nextLine();

            // Read the full name, including spaces
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();

            // Read marks for all five subjects
            int javaMarks = readMarks(scanner, "Java");
            int pythonMarks = readMarks(scanner, "Python");
            int sqlMarks = readMarks(scanner, "SQL");
            int htmlMarks = readMarks(scanner, "HTML");
            int cssMarks = readMarks(scanner, "CSS");

            // Create a student object using the entered details
            Student student = new Student(
                    rollNumber, name, javaMarks, pythonMarks,
                    sqlMarks, htmlMarks, cssMarks);

            // Ask whether the teacher has verified the result
            System.out.print("Teacher verified? (Y/N): ");
            String verification = scanner.next();

            // Verify the result only when the answer is Y
            if (verification.equalsIgnoreCase("Y")) {
                student.verifyResult();
            }

            // Store the student object in the collection
            students.add(student);
        }

        // Create a separate list for eligible rank holders
        ArrayList rankHolders = new ArrayList();

        // Create an iterator to access all students
        Iterator iterator = students.iterator();

        // Check each student in the collection
        while (iterator.hasNext()) {

            // Retrieve and cast the next object to Student
            Student student = (Student) iterator.next();

            // Include only students who passed and are verified
            if (student.isPassed() && student.isVerified()) {
                rankHolders.add(student);
            }
        }

        // Sort rank holders by total marks in descending order
        for (int i = 0; i < rankHolders.size() - 1; i++) {

            for (int j = i + 1; j < rankHolders.size(); j++) {

                // Retrieve the two students to compare
                Student first = (Student) rankHolders.get(i);
                Student second = (Student) rankHolders.get(j);

                // Swap their positions if the second scored higher
                if (second.calculateTotal() > first.calculateTotal()) {
                    rankHolders.set(i, second);
                    rankHolders.set(j, first);
                }
            }
        }

        // Display the rank holders
        System.out.println("\n===== RANK HOLDERS =====");

        // Check whether any student is eligible
        if (rankHolders.size() == 0) {
            System.out.println("No eligible rank holders.");
        }

        // Display each eligible student's rank and result
        for (int i = 0; i < rankHolders.size(); i++) {

            // Retrieve the student at the current position
            Student student = (Student) rankHolders.get(i);

            // Convert the list position to a rank starting at 1
            System.out.println("Rank: " + (i + 1));

            // Display the student's marks, percentage and grade
            student.displayStudent();

            // Separate each student's result
            System.out.println("-------------------------");
        }

        // Close the Scanner after all input is complete
        scanner.close();
    }

    // Read and validate marks for one subject
    public static int readMarks(Scanner scanner, String subject) {

        // Ask for marks in the specified subject
        System.out.print("Enter " + subject + " marks (0-100): ");
        int marks = scanner.nextInt();

        // Repeat if the marks are outside the allowed range
        while (marks < 0 || marks > 100) {

            System.out.println("Invalid marks. Enter 0 to 100.");

            // Read the marks again
            System.out.print("Enter " + subject + " marks (0-100): ");
            marks = scanner.nextInt();
        }

        // Return the valid marks to the calling statement
        return marks;
    }
}