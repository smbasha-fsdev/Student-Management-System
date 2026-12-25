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