# Student Management System — Oracle Database Module

## 1. Module Overview

This module implements the Oracle database structure for the Student Management System.

The Oracle database is maintained separately from the MySQL database while following the same student record structure and business rules.

The module includes:

- Oracle project user creation
- Database permissions
- Tablespace configuration
- Students table creation
- Primary key constraint
- Default column value
- Student record insertion
- Student verification
- Rank holder calculation
- Database structure validation

## 2. Tools and Technologies

| Tool / Technology | Purpose |
|---|---|
| Oracle Database | Relational database management |
| Oracle SQL*Plus 10.2.0.1.0 | Execute SQL commands |
| Visual Studio Code | Maintain SQL scripts and documentation |
| Git | Version control |
| SQL | Database operations |

## 3. Project File Structure

```text
Student-Management-System/
├── database/
│   ├── students.sql
│   └── students-oracle.sql
└── Documentation/
    ├── Java-JDBC-Module.md
    └── Oracle-Database-Module.md
```

## 4. Oracle Project User

A separate Oracle user is created for the project instead of creating application tables under the SYSTEM administrative account.

Project username:

```text
STUDENT_MANAGEMENT
```

### Create the project user

```sql
CREATE USER student_management IDENTIFIED BY <your_password>;
```

Replace `<your_password>` with your own password before executing.

Passwords must not be stored in the project documentation or committed to GitHub.

### Grant connection permission

```sql
GRANT CREATE SESSION TO student_management;
```

### Grant table creation permission

```sql
GRANT CREATE TABLE TO student_management;
```

### Allocate storage quota

```sql
ALTER USER student_management QUOTA 50M ON USERS;
```

### Set the default tablespace

```sql
ALTER USER student_management DEFAULT TABLESPACE USERS;
```

These administrative commands were executed using the SYSTEM account.

### Connect as the project user

```sql
CONNECT student_management
```

Enter the password when prompted.

### Verify the current user

```sql
SELECT USER FROM dual;
```

Actual result:

```text
STUDENT_MANAGEMENT
```

## 5. Students Table Structure

Table name: `STUDENTS`

| Column | Oracle data type | Constraint / Default |
|---|---|---|
| ROLL_NUMBER | NUMBER(10) | PRIMARY KEY |
| STUDENT_NAME | VARCHAR2(100) | NOT NULL |
| JAVA_MARKS | NUMBER(3) | NOT NULL |
| PYTHON_MARKS | NUMBER(3) | NOT NULL |
| SQL_MARKS | NUMBER(3) | NOT NULL |
| HTML_MARKS | NUMBER(3) | NOT NULL |
| CSS_MARKS | NUMBER(3) | NOT NULL |
| VERIFIED | NUMBER(1) | DEFAULT 0, nullable |

## 6. Oracle Table Creation Script

File location:

```text
database/students-oracle.sql
```

Complete SQL script:

```sql
-- Student Management System
-- Oracle Database - Students Table
-- Run as STUDENT_MANAGEMENT.
-- Create the students table in the project schema.

CREATE TABLE students (
    roll_number   NUMBER(10) PRIMARY KEY,
    student_name  VARCHAR2(100) NOT NULL,
    java_marks    NUMBER(3) NOT NULL,
    python_marks  NUMBER(3) NOT NULL,
    sql_marks     NUMBER(3) NOT NULL,
    html_marks    NUMBER(3) NOT NULL,
    css_marks     NUMBER(3) NOT NULL,
    verified      NUMBER(1) DEFAULT 0
);
```

### Execute the saved SQL script

At the SQL*Plus prompt, execute the script using its actual file path.

```sql
@C:\Users\LENOVO\Documents\GitHub-New-Account-Projects\Student-Management-System\database\students-oracle.sql
```

Actual result:

```text
Table created.
```

## 7. Table Creation Verification

Execute the following query to display the tables belonging to the current user:

```sql
SELECT table_name FROM user_tables;
```

Actual result:

```text
STUDENTS
```

### Check table structure

```sql
DESC students
```

Actual result:

```text
Name             Null?       Type
---------------  ----------  -------------
ROLL_NUMBER      NOT NULL    NUMBER(10)
STUDENT_NAME     NOT NULL    VARCHAR2(100)
JAVA_MARKS       NOT NULL    NUMBER(3)
PYTHON_MARKS     NOT NULL    NUMBER(3)
SQL_MARKS        NOT NULL    NUMBER(3)
HTML_MARKS       NOT NULL    NUMBER(3)
CSS_MARKS        NOT NULL    NUMBER(3)
VERIFIED                     NUMBER(1)
```

The table contains eight columns.

### Check the default value

```sql
SELECT data_default FROM user_tab_columns WHERE table_name = 'STUDENTS' AND column_name = 'VERIFIED';
```

Actual result:

```text
0
```

### Check the primary key

```sql
SELECT constraint_name, constraint_type FROM user_constraints WHERE table_name = 'STUDENTS' AND constraint_type = 'P';
```

Actual result:

```text
SYS_C004142    P
```

`P` represents a primary key constraint.

### Check the primary key column

```sql
SELECT column_name FROM user_cons_columns WHERE table_name = 'STUDENTS' AND constraint_name = 'SYS_C004142';
```

Expected result:

```text
ROLL_NUMBER
```

The system-generated constraint name may differ when the table is created in another database.

## 8. Student Record Insertion

### Insert Basha

```sql
INSERT INTO students (roll_number, student_name, java_marks, python_marks, sql_marks, html_marks, css_marks) VALUES (101, 'Basha', 98, 65, 89, 76, 45);
```

Actual result:

```text
1 row created.
```

The `verified` column was omitted to test its default value.

Oracle automatically assigned `0` to the `verified` column.

### Display the inserted record

```sql
SELECT * FROM students;
```

Actual values:

| Roll number | Name | Java | Python | SQL | HTML | CSS | Verified |
|---:|---|---:|---:|---:|---:|---:|---:|
| 101 | Basha | 98 | 65 | 89 | 76 | 45 | 0 |

### Save the record

```sql
COMMIT;
```

Actual result:

```text
Commit complete.
```

### Insert Rahul

```sql
INSERT INTO students (roll_number, student_name, java_marks, python_marks, sql_marks, html_marks, css_marks, verified) VALUES (104, 'Rahul', 95, 90, 92, 85, 85, 1);
```

Actual result:

```text
1 row created.
```

### Save the record

```sql
COMMIT;
```

Actual result:

```text
Commit complete.
```

## 9. Display All Students

```sql
SELECT * FROM students ORDER BY roll_number;
```

Initial records:

| Roll number | Name | Java | Python | SQL | HTML | CSS | Verified |
|---:|---|---:|---:|---:|---:|---:|---:|
| 101 | Basha | 98 | 65 | 89 | 76 | 45 | 0 |
| 104 | Rahul | 95 | 90 | 92 | 85 | 85 | 1 |

## 10. Student Verification

A student must be verified by the teacher before being included in the rank holder list.

Verification values:

| Value | Meaning |
|---:|---|
| 0 | Not verified |
| 1 | Verified |

### Verify Basha

```sql
UPDATE students SET verified = 1 WHERE roll_number = 101;
```

Actual result:

```text
1 row updated.
```

### Check verification status

```sql
SELECT roll_number, student_name, verified FROM students ORDER BY roll_number;
```

Actual result:

| Roll number | Student name | Verified |
|---:|---|---:|
| 101 | Basha | 1 |
| 104 | Rahul | 1 |

### Save the update

```sql
COMMIT;
```

Actual result:

```text
Commit complete.
```

## 11. Rank Holder Business Rules

A student qualifies for the rank holder list only when:

- The student is verified by the teacher.
- Java marks are at least 40.
- Python marks are at least 40.
- SQL marks are at least 40.
- HTML marks are at least 40.
- CSS marks are at least 40.

Each subject is evaluated out of 100 marks.

Maximum total marks: 500.

### Total marks formula

```text
Total Marks = Java + Python + SQL + HTML + CSS
```

### Percentage formula

```text
Percentage = (Total Marks / 500) * 100
```

Simplified formula:

```text
Percentage = Total Marks / 5
```

### Basha calculation

```text
Total Marks = 98 + 65 + 89 + 76 + 45
            = 373

Percentage = 373 / 5
           = 74.6%
```

### Rahul calculation

```text
Total Marks = 95 + 90 + 92 + 85 + 85
            = 447

Percentage = 447 / 5
           = 89.4%
```

## 12. Rank Holder Query

```sql
SELECT RANK() OVER (ORDER BY total_marks DESC) AS rank_position, roll_number, student_name, total_marks, percentage FROM (SELECT roll_number, student_name, (java_marks + python_marks + sql_marks + html_marks + css_marks) AS total_marks, (java_marks + python_marks + sql_marks + html_marks + css_marks) / 5 AS percentage FROM students WHERE verified = 1 AND java_marks >= 40 AND python_marks >= 40 AND sql_marks >= 40 AND html_marks >= 40 AND css_marks >= 40) ORDER BY rank_position, roll_number;
```

Actual and verified result:

| Rank | Roll number | Student name | Total marks | Percentage |
|---:|---:|---|---:|---:|
| 1 | 104 | Rahul | 447/500 | 89.4% |
| 2 | 101 | Basha | 373/500 | 74.6% |

### RANK() function

The Oracle `RANK()` analytic function assigns ranks according to total marks in descending order.

Students with equal total marks receive the same rank.

Example:

| Student | Total marks | Rank |
|---|---:|---:|
| Student A | 450 | 1 |
| Student B | 450 | 1 |
| Student C | 420 | 3 |

This follows competition ranking, matching the intended Java rank holder logic.

## 13. Errors Encountered and Resolutions

### ORA-00923 — FROM keyword not found where expected

Cause:

Spaces were missing between SQL keywords during copy and paste.

Incorrect:

```sql
SELECT table_nameFROM user_tablesWHERE table_name = 'STUDENTS';
```

Correct:

```sql
SELECT table_name FROM user_tables WHERE table_name = 'STUDENTS';
```

### ORA-00922 — Missing or invalid option

Cause:

A missing space between the username and the QUOTA keyword.

Incorrect:

```sql
ALTER USER student_managementQUOTA 50M ON USERS;
```

Correct:

```sql
ALTER USER student_management QUOTA 50M ON USERS;
```

### ORA-01017 — Invalid username/password

Resolution:

Reconnect as SYSTEM and reset the project user's password using the SQL*Plus PASSWORD command.

```sql
PASSWORD student_management
```

Enter the new password when prompted, then reconnect as the project user.

```sql
CONNECT student_management
```

### SP2-0310 — Unable to open file

Cause:

An example file path was used instead of the actual Windows file path.

Resolution:

Use the actual location of the saved Oracle SQL script.

```sql
@C:\Users\LENOVO\Documents\GitHub-New-Account-Projects\Student-Management-System\database\students-oracle.sql
```

### ORA-01950 — No privileges on tablespace SYSTEM

Cause:

The project user attempted to create the table in the SYSTEM tablespace while its storage quota was allocated on USERS.

Resolution:

Reconnect as SYSTEM and execute:

```sql
ALTER USER student_management DEFAULT TABLESPACE USERS;
```

Reconnect as the project user and execute the table creation script.

```sql
CONNECT student_management
```

```sql
@C:\Users\LENOVO\Documents\GitHub-New-Account-Projects\Student-Management-System\database\students-oracle.sql
```

Actual result:

```text
Table created.
```

## 14. SQL*Plus Formatting

SQL*Plus may display column headings repeatedly or wrap records across multiple lines because of its display width and page settings.

This does not mean duplicate records exist.

Optional display settings:

```sql
SET LINESIZE 150
```

```sql
SET PAGESIZE 50
```

```sql
COLUMN student_name FORMAT A20
```

These commands change the display format, not the stored data.

To avoid missing spaces when copying queries into SQL*Plus, use single-line SQL statements where practical.

## 15. Testing Summary

| Test | Status |
|---|---|
| SQL*Plus connection | Passed |
| Project user creation | Passed |
| CREATE SESSION permission | Passed |
| CREATE TABLE permission | Passed |
| USERS tablespace quota | Passed |
| Default tablespace configuration | Passed |
| Students table creation | Passed |
| Eight-column structure | Passed |
| Primary key constraint | Passed |
| VERIFIED default value | Passed |
| Insert Basha | Passed |
| Insert Rahul | Passed |
| Commit records | Passed |
| Update verification status | Passed |
| Filter eligible students | Passed |
| Rank holder calculation | Passed |

## 16. Module Conclusion

The Oracle database module successfully supports the student table structure, student insertion, verification, transaction commits and rank holder calculation.

The Oracle database setup is complete for the operations tested in this module.

Future work includes integrating Oracle with the Java application through an Oracle JDBC connection.

The existing MySQL JDBC implementation remains separate.