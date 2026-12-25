-- Select the project database
USE STUDENT_MANAGEMENT_SYSTEM;

-- Retrieve verified students who passed all five subjects
SELECT *
FROM students
WHERE verified = TRUE
  AND java_marks >= 40
  AND python_marks >= 40
  AND sql_marks >= 40
  AND html_marks >= 40
  AND css_marks >= 40;