# Student Management System — Java JDBC Module

## Project Overview

The Java JDBC module is a console-based application that manages student
records in a MySQL database.

Users can insert, display, search, verify, update and delete student records.

The application also ranks eligible students by total marks and
displays their percentage and grade.

Only teacher-verified students who score at least 40 marks in each of the
five subjects are eligible for ranking.

## Technologies and Tools

| Technology or tool | Purpose |
|---|---|
| Java | Application logic and console menu |
| JDBC | Communication between Java and MySQL |
| MySQL | Storage and retrieval of student records |
| MySQL Workbench | Viewing and managing the database |
| Eclipse IDE | Writing, running and testing Java code |
| Visual Studio Code | Maintaining project documentation |

## Java Classes and Responsibilities

| Class | Responsibility |
|---|---|
| Student | Represents a student and calculates total marks, percentage and grade. |
| DatabaseConnection | Establishes the JDBC connection to MySQL. |
| StudentDAO | Inserts, retrieves, verifies, updates and deletes student records. |
| RankService | Sorts eligible students by total marks and displays their ranks. |
| StudentManagementApp | Displays the main menu and handles user input. |

## Menu Operations

| Option | Operation | Description |
|---|---|---|
| 1 | Insert Student | Adds a new student with marks for five subjects. |
| 2 | Display All Students | Displays all student records and verification status. |
| 3 | Search Student | Finds a student using the roll number. |
| 4 | Verify Student | Marks a student record as teacher-verified. |
| 5 | Update SQL Marks | Updates SQL marks and resets teacher verification. |
| 6 | Delete Student | Deletes a student record after confirmation. |
| 7 | Display Rank Holders | Displays ranks, total marks, percentage and grade for eligible students. |
| 0 | Exit | Closes the application. |

## Java Concepts Used

| Concept | Usage in the project |
|---|---|
| Classes and Objects | Represent students and manage application operations. |
| Encapsulation | Store student data in private fields and access it through methods. |
| JDBC | Connect Java to MySQL and execute SQL queries. |
| PreparedStatement | Execute parameterized SQL queries. |
| ResultSet | Read student records returned by MySQL. |
| Collections Framework | Store eligible students in an ArrayList for ranking. |
| Iterator | Traverse the student collection. |
| String | Store student names and user input. |
| StringBuilder | Build an individual student's rank report. |
| StringBuffer | Combine individual reports into the complete rank report. |
| Exception Handling | Handle database errors and invalid integer input. |
| Loops and Switch | Repeat the main menu and execute the selected operation. |

## Rank Calculation

### Eligibility

A student is eligible for ranking only when:

- The teacher has verified the student.
- The student has scored at least 40 marks in each of the five subjects.

### Total Marks

Total Marks = Java + Python + SQL + HTML + CSS

Maximum Total Marks = 500

### Percentage

Percentage = (Total Marks / 500.0) * 100

### Ranking Rules

- Students are sorted by total marks in descending order.
- The student with the highest total receives Rank 1.
- Students with equal total marks receive the same rank.
- After a tie, the next rank is based on the student's position
  in the sorted list.

### Example

| Rank | Student Name | Total Marks | Percentage | Grade |
|---|---|---|---|---|
| 1 | Rahul | 447/500 | 89.4% | A |
| 2 | Basha | 373/500 | 74.6% | B |

## Database Structure

### Database Information

- Database Name: STUDENT_MANAGEMENT_SYSTEM
- Table Name: students
- Storage Engine: InnoDB
- Character Set: utf8mb4
- Collation: utf8mb4_0900_ai_ci
- Primary Key: roll_number

### Table Structure

| Column Name | Data Type | Null Allowed | Default | Key |
|---|---|---|---|---|
| roll_number | INT | No | None | PRIMARY KEY |
| student_name | VARCHAR(100) | No | None | |
| java_marks | INT | No | None | |
| python_marks | INT | No | None | |
| sql_marks | INT | No | None | |
| html_marks | INT | No | None | |
| css_marks | INT | No | None | |
| verified | TINYINT(1) | Yes | 0 | |

### Column Responsibilities

| Column Name | Description |
|---|---|
| roll_number | Uniquely identifies each student. |
| student_name | Stores the student's name, up to 100 characters. |
| java_marks | Stores Java subject marks. |
| python_marks | Stores Python subject marks. |
| sql_marks | Stores SQL subject marks. |
| html_marks | Stores HTML subject marks. |
| css_marks | Stores CSS subject marks. |
| verified | Stores the teacher verification status. |

### Subjects

- Java
- Python
- SQL
- HTML
- CSS

Each subject is marked out of 100, giving a maximum total of 500.

The Java application validates marks within the range of 0 to 100.

### Teacher Verification

- 0 represents an unverified student.
- 1 represents a verified student.
- New student records start as unverified.
- Updating SQL marks resets verification so the teacher can verify
  the record again.

### Primary Key

The roll_number column is the primary key of the students table.

It uniquely identifies each student record and does not allow
duplicate or NULL values.

### SQL Queries for Database Inspection

Display the table structure:

`DESCRIBE students;`

Display the complete table definition:

`SHOW CREATE TABLE students;`

Display all student records:

`SELECT * FROM students;`

## CRUD Operations

CRUD stands for Create, Read, Update and Delete.

| CRUD Operation | SQL Command | Project Feature |
|---|---|---|
| Create | INSERT | Insert a new student. |
| Read | SELECT | Display all students, search by roll number and retrieve eligible rank holders. |
| Update | UPDATE | Verify a student or update SQL marks. |
| Delete | DELETE | Remove a student after confirmation. |

## Testing Results

| Test Case | Input | Actual Result | Status |
|---|---|---|---|
| Display all students | Option 2 | Displayed both student records. | Passed |
| Search existing student | Roll number 101 | Displayed Basha's details. | Passed |
| Search nonexistent student | Roll number 999 | Displayed "Student not found." | Passed |
| Verify student | Roll number 101 | Displayed "Student verified successfully." | Passed |
| Display rank holders | Option 7 | Displayed Rahul as Rank 1 and Basha as Rank 2. | Passed |
| Exit application | Option 0 | Closed the application. | Passed |

### Rank Report Output

| Rank | Roll Number | Student Name | Total Marks | Percentage | Grade |
|---|---|---|---|---|---|
| 1 | 104 | Rahul | 447/500 | 89.4% | A |
| 2 | 101 | Basha | 373/500 | 74.6% | B |

## Module Summary

The Java JDBC module manages student records through a console menu
and a MySQL database.

It supports CRUD operations, teacher verification and rank reporting.
The application uses an ArrayList and an Iterator to process eligible
students, and StringBuilder and StringBuffer to build the rank report.

The rank report displays each eligible student's rank, roll number,
name, total marks, percentage and grade.


## Eclipse Setup — MySQL JDBC Driver

### Prerequisites

- Java Development Kit (JDK 21 or compatible)
- Eclipse IDE
- MySQL Server
- MySQL Connector/J

### Configure MySQL Connector/J

1. Download and extract MySQL Connector/J.
2. Open the `java-jdbc` project in Eclipse.
3. Right-click the project and select **Properties**.
4. Select **Java Build Path**.
5. Open the **Libraries** tab.
6. Select **Add External JARs**.
7. Locate and select the MySQL Connector/J `.jar` file.
8. Click **Apply and Close**.

### Configure Database Credentials

1. Open the `java-jdbc` folder.
2. Copy `db.example.properties`.
3. Rename the copied file to `db.properties`.
4. Enter your local MySQL username and password.
5. Verify that the `STUDENT_MANAGEMENT_SYSTEM` database exists.

The `db.properties` file is excluded from Git using `.gitignore` to protect local database credentials.