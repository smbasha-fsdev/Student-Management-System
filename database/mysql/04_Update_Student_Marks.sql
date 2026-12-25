-- Select the project database
USE STUDENT_MANAGEMENT_SYSTEM;

-- Update HTML marks and reset verification
UPDATE students
SET html_marks = 76,
    verified = FALSE
WHERE roll_number = 101;

-- Display the updated student record
SELECT * FROM students
WHERE roll_number = 101;