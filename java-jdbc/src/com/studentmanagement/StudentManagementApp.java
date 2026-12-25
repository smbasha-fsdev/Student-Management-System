package com.studentmanagement;

import java.sql.SQLException;
import java.util.Scanner;

public class StudentManagementApp {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        RankService rankService = new RankService();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Insert Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Verify Student");
            System.out.println("5. Update SQL Marks");
            System.out.println("6. Delete Student");
            System.out.println("7. Display Rank Holders");
            System.out.println("0. Exit");

            choice = readInt(sc, "Enter your choice: ");

            try {
                switch (choice) {

                    case 1:
                        int rollNumber = readInt(sc, "Enter roll number: ");

                        System.out.print("Enter student name: ");
                        String name = sc.nextLine();

                        int javaMarks = readInt(sc, "Enter Java marks: ");
                        int pythonMarks = readInt(sc, "Enter Python marks: ");
                        int sqlMarks = readInt(sc, "Enter SQL marks: ");
                        int htmlMarks = readInt(sc, "Enter HTML marks: ");
                        int cssMarks = readInt(sc, "Enter CSS marks: ");

                        dao.insertStudent(
                                rollNumber, name,
                                javaMarks, pythonMarks, sqlMarks,
                                htmlMarks, cssMarks
                        );
                        break;

                    case 2:
                        dao.displayAllStudents();
                        break;

                    case 3:
                        int searchRoll = readInt(sc,
                                "Enter roll number to search: ");

                        dao.searchStudent(searchRoll);
                        break;

                    case 4:
                        int verifyRoll = readInt(sc,
                                "Enter roll number to verify: ");

                        dao.verifyStudent(verifyRoll);
                        break;

                    case 5:
                        int updateRoll = readInt(sc,
                                "Enter roll number to update: ");

                        int newSqlMarks = readInt(sc,
                                "Enter new SQL marks: ");

                        dao.updateSqlMarks(updateRoll, newSqlMarks);
                        break;

                    case 6:
                        int deleteRoll = readInt(sc,
                                "Enter roll number to delete: ");

                        System.out.print("Confirm deletion (Y/N): ");
                        String confirmation = sc.nextLine();

                        if (confirmation.equalsIgnoreCase("Y")) {
                            dao.deleteStudent(deleteRoll);
                        } else {
                            System.out.println("Deletion cancelled.");
                        }
                        break;

                    case 7:
                        rankService.displayRankHolders();
                        break;

                    case 0:
                        System.out.println("Application closed.");
                        break;

                    default:
                        System.out.println("Invalid menu choice.");
                }

            } catch (SQLException e) {
                System.out.println("Database operation failed.");
                e.printStackTrace();
            }

        } while (choice != 0);

        sc.close();
    }

    // Read an integer and handle invalid input
    public static int readInt(Scanner sc, String message) {

        while (true) {
            System.out.print(message);
            String input = sc.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter an integer.");
            }
        }
    }
}