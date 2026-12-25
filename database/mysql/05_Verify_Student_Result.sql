-- Select the project database
USE STUDENT_MANAGEMENT_SYSTEM;

-- Teacher verifies Basha's corrected result
UPDATE students
SET verified = TRUE
WHERE roll_number = 101;

-- Display Basha's complete record
SELECT * FROM students
WHERE roll_number = 101;