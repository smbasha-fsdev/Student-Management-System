# Student Management System — Frontend Module

## Overview

The frontend provides a browser-based interface for managing student records. It uses HTML, CSS and JavaScript.

Student records are currently saved in the browser's Local Storage. The frontend is not yet connected to the Java JDBC module or a database.

## Folder Structure

```text
Frontend/
├── index.html
├── css/
│   └── style.css
└── js/
    └── script.js
```

## Technologies Used

| Technology | Purpose |
|---|---|
| HTML5 | Page structure, forms, dashboard and student records table |
| CSS3 | Page styling and responsive layout |
| JavaScript | Validation, calculations and student record management |
| Local Storage | Saving student records in the browser |

## Features

- Register students with a unique roll number.
- Enter marks for Java, Python, SQL, HTML and CSS.
- Validate marks between 0 and 100.
- Calculate total marks, percentage and pass/fail status.
- Search for a student by roll number.
- Update marks for an individual student.
- Verify or unverify a student.
- Rank verified students who have passed all five subjects.
- Delete an individual student after confirmation.
- Display dashboard statistics.
- Preserve records after refreshing or reopening the webpage.

## How to Run the Frontend

1. Open the `Student-Management-System` project folder in VS Code.
2. Open `Frontend/index.html` in your browser using the same preview or local server used during development.
3. Enter the student details and marks.
4. Click **Add Student**.
5. Check the student records table and dashboard.

## Calculation Rules

- **Total marks:** Sum of marks across all five subjects.
- **Percentage:** Total marks divided by 5.
- **Passed:** Marks are at least 35 in every subject.
- **Failed:** Marks are below 35 in at least one subject.
- **Rank:** Assigned only to verified students who passed all five subjects, based on total marks. Students with equal totals share a rank.

## Sample Student Record

| Field | Value |
|---|---|
| Roll number | 101 |
| Student name | Basha |
| Java | 98 |
| Python | 65 |
| SQL | 89 |
| HTML | 76 |
| CSS | 45 |
| Verified | Yes |
| Total | 373 |
| Percentage | 74.60% |
| Result | Passed |
| Rank | 1 (if the only eligible student) |

## Student Actions

| Action | Behaviour |
|---|---|
| Update Marks | Opens the selected student's marks form. |
| Verify / Unverify | Changes only the selected student's verification status. |
| Delete | Removes only the selected student's record after confirmation. |
| Search | Highlights the record matching the entered roll number. |

## Local Storage

The JavaScript file stores student records under the key `studentManagementSystemStudents`.

Records persist across page refreshes and browser sessions when the page is opened using the same browser and origin. They are not shared with other browsers or devices. Clearing the site's stored data removes the records.

## Manual Testing

1. Register a student and confirm the calculated total and percentage.
2. Refresh the page and confirm the record remains visible.
3. Close and reopen the page using the same method.
4. Register a second student with a different roll number.
5. Update one student's marks and verify that the other record is unchanged.
6. Delete one student and refresh the page.
7. Confirm that the remaining student's record is still visible.

## Current Limitation

The frontend uses browser-based storage only. Connecting it to the Java backend and database is a future integration step.