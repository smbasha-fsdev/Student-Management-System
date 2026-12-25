-- Select the project database
USE STUDENT_MANAGEMENT_SYSTEM;

-- Create the Student table
CREATE TABLE students (
    roll_number INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    java_marks INT NOT NULL,
    python_marks INT NOT NULL,
    sql_marks INT NOT NULL,
    html_marks INT NOT NULL,
    css_marks INT NOT NULL,
    verified BOOLEAN DEFAULT FALSE
);

-- Display the table structure
DESC students;