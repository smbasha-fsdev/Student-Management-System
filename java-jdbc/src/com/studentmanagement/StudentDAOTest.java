package com.studentmanagement;

import java.sql.SQLException;

public class StudentDAOTest {

    public static void main(String[] args) {

        try {

            // Create a RankService object
            RankService service = new RankService();

            // Display student rank holders
            service.displayRankHolders();

        } catch (SQLException e) {

            System.out.println("Error retrieving student records.");
            System.out.println(e.getMessage());
        }
    }
}