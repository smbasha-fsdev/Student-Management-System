-- Select the project database
USE STUDENT_MANAGEMENT_SYSTEM;

-- Insert sample student records
INSERT INTO students
(
    roll_number,
    student_name,
    java_marks,
    python_marks,
    sql_marks,
    html_marks,
    css_marks,
    verified
)
VALUES
(101, 'Basha', 98, 65, 89, 36, 45, TRUE),
(104, 'Rahul', 89, 98, 95, 96, 69, TRUE);

-- Display all student records
SELECT * FROM students;
