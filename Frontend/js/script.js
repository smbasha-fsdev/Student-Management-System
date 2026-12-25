// Store student records in an array
let students = [];

// Local Storage key
const STORAGE_KEY = "studentManagementSystemStudents";

// Track the student being edited or searched
let editingRollNumber = null;
let searchedRollNumber = null;

// Get HTML elements
const studentForm = document.getElementById("studentForm");
const studentTableBody = document.getElementById("studentTableBody");
const searchForm = document.getElementById("searchForm");
const searchMessage = document.getElementById("searchMessage");
const updateSection = document.getElementById("update-marks");
const updateForm = document.getElementById("updateForm");

// Save student records to Local Storage
function saveStudents() {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(students));
}

// Load student records from Local Storage
function loadStudents() {
    const savedStudents = localStorage.getItem(STORAGE_KEY);

    if (savedStudents !== null) {
        students = JSON.parse(savedStudents);
    } else {
        students = [];
    }
}

// Calculate total, percentage and result
function calculateResult(student) {
    student.total = student.javaMarks + student.pythonMarks
                  + student.sqlMarks + student.htmlMarks
                  + student.cssMarks;

    student.percentage = student.total / 5;

    if (student.javaMarks >= 35 &&
        student.pythonMarks >= 35 &&
        student.sqlMarks >= 35 &&
        student.htmlMarks >= 35 &&
        student.cssMarks >= 35) {

        student.result = "Passed";

    } else {
        student.result = "Failed";
    }
}

// Validate marks
function validMarks(marks) {
    for (let i = 0; i < marks.length; i++) {
        if (!Number.isInteger(marks[i]) ||
            marks[i] < 0 || marks[i] > 100) {

            alert("All marks must be integers between 0 and 100.");
            return false;
        }
    }

    return true;
}

// Add a student
studentForm.addEventListener("submit", function (event) {
    event.preventDefault();

    const rollNumber = Number(
        document.getElementById("rollNumber").value
    );

    const studentName = document.getElementById("studentName").value.trim();

    const javaMarks = Number(document.getElementById("javaMarks").value);
    const pythonMarks = Number(document.getElementById("pythonMarks").value);
    const sqlMarks = Number(document.getElementById("sqlMarks").value);
    const htmlMarks = Number(document.getElementById("htmlMarks").value);
    const cssMarks = Number(document.getElementById("cssMarks").value);

    const verified = document.getElementById("verified").value === "1";

    if (!Number.isInteger(rollNumber) || rollNumber < 1) {
        alert("Please enter a valid roll number.");
        return;
    }

    if (studentName === "") {
        alert("Please enter a student name.");
        return;
    }

    for (let i = 0; i < students.length; i++) {
        if (students[i].rollNumber === rollNumber) {
            alert("This roll number already exists.");
            return;
        }
    }

    const marks = [
        javaMarks, pythonMarks, sqlMarks, htmlMarks, cssMarks
    ];

    if (!validMarks(marks)) {
        return;
    }

    const student = {
        rollNumber: rollNumber,
        studentName: studentName,
        javaMarks: javaMarks,
        pythonMarks: pythonMarks,
        sqlMarks: sqlMarks,
        htmlMarks: htmlMarks,
        cssMarks: cssMarks,
        verified: verified,
        rank: "-"
    };

    calculateResult(student);
    students.push(student);

    refreshDashboard();
    studentForm.reset();
});

// Calculate ranks for verified students who passed
function calculateRanks() {
    const eligibleStudents = [];

    for (let i = 0; i < students.length; i++) {
        students[i].rank = "-";

        if (students[i].verified &&
            students[i].result === "Passed") {

            eligibleStudents.push(students[i]);
        }
    }

    eligibleStudents.sort(function (a, b) {
        return b.total - a.total;
    });

    let currentRank = 0;

    for (let i = 0; i < eligibleStudents.length; i++) {
        if (i === 0 ||
            eligibleStudents[i].total !== eligibleStudents[i - 1].total) {

            currentRank = i + 1;
        }

        eligibleStudents[i].rank = currentRank;
    }
}

// Find a student by roll number
function findStudent(rollNumber) {
    for (let i = 0; i < students.length; i++) {
        if (students[i].rollNumber === rollNumber) {
            return students[i];
        }
    }

    return null;
}

// Search for a student
searchForm.addEventListener("submit", function (event) {
    event.preventDefault();

    const rollNumber = Number(
        document.getElementById("searchRollNumber").value
    );

    const student = findStudent(rollNumber);

    if (student !== null) {
        searchedRollNumber = rollNumber;

        searchMessage.textContent =
            "Student found: " + student.studentName +
            " (Roll Number: " + student.rollNumber + ").";

    } else {
        searchedRollNumber = null;
        searchMessage.textContent = "Student not found.";
    }

    displayStudents();
});

// Clear search
searchForm.addEventListener("reset", function () {
    searchedRollNumber = null;
    searchMessage.textContent = "";
    displayStudents();
});

// Open the update marks form
function openUpdateForm(rollNumber) {
    const student = findStudent(rollNumber);

    if (student === null) {
        return;
    }

    editingRollNumber = rollNumber;

    document.getElementById("updateRollNumber").value = student.rollNumber;
    document.getElementById("updateStudentName").value = student.studentName;
    document.getElementById("updateJavaMarks").value = student.javaMarks;
    document.getElementById("updatePythonMarks").value = student.pythonMarks;
    document.getElementById("updateSqlMarks").value = student.sqlMarks;
    document.getElementById("updateHtmlMarks").value = student.htmlMarks;
    document.getElementById("updateCssMarks").value = student.cssMarks;

    updateSection.hidden = false;
    updateSection.scrollIntoView({ behavior: "smooth" });
}

// Save updated marks
updateForm.addEventListener("submit", function (event) {
    event.preventDefault();

    const student = findStudent(editingRollNumber);

    if (student === null) {
        return;
    }

    const javaMarks = Number(document.getElementById("updateJavaMarks").value);
    const pythonMarks = Number(document.getElementById("updatePythonMarks").value);
    const sqlMarks = Number(document.getElementById("updateSqlMarks").value);
    const htmlMarks = Number(document.getElementById("updateHtmlMarks").value);
    const cssMarks = Number(document.getElementById("updateCssMarks").value);

    const marks = [
        javaMarks, pythonMarks, sqlMarks, htmlMarks, cssMarks
    ];

    if (!validMarks(marks)) {
        return;
    }

    student.javaMarks = javaMarks;
    student.pythonMarks = pythonMarks;
    student.sqlMarks = sqlMarks;
    student.htmlMarks = htmlMarks;
    student.cssMarks = cssMarks;

    calculateResult(student);
    closeUpdateForm();
    refreshDashboard();

    alert("Student marks updated successfully.");
});

// Close the update form
function closeUpdateForm() {
    editingRollNumber = null;
    updateForm.reset();
    updateSection.hidden = true;
}

// Cancel marks update
document.getElementById("cancelUpdate").addEventListener("click", function () {
    closeUpdateForm();
});

// Display all student records
function displayStudents() {
    studentTableBody.innerHTML = "";

    if (students.length === 0) {
        const row = document.createElement("tr");
        const cell = document.createElement("td");

        cell.colSpan = 13;
        cell.textContent = "No student records available.";

        row.appendChild(cell);
        studentTableBody.appendChild(row);
        return;
    }

    for (let i = 0; i < students.length; i++) {
        const student = students[i];
        const row = document.createElement("tr");

        if (student.rollNumber === searchedRollNumber) {
            row.classList.add("searched-student");
        }

        const values = [
            student.rollNumber,
            student.studentName,
            student.javaMarks,
            student.pythonMarks,
            student.sqlMarks,
            student.htmlMarks,
            student.cssMarks,
            student.total,
            student.percentage.toFixed(2) + "%",
            student.result,
            student.verified ? "Yes" : "No",
            student.rank
        ];

        for (let j = 0; j < values.length; j++) {
            const cell = document.createElement("td");
            cell.textContent = values[j];
            row.appendChild(cell);
        }

        const actionCell = document.createElement("td");

        const updateButton = document.createElement("button");
        updateButton.type = "button";
        updateButton.textContent = "Update Marks";
        updateButton.className = "update-button";

        updateButton.addEventListener("click", function () {
            openUpdateForm(student.rollNumber);
        });

        const verifyButton = document.createElement("button");
        verifyButton.type = "button";
        verifyButton.textContent = student.verified ? "Unverify" : "Verify";
        verifyButton.className = "verify-button";

        verifyButton.addEventListener("click", function () {
            toggleVerification(student.rollNumber);
        });

        const deleteButton = document.createElement("button");
        deleteButton.type = "button";
        deleteButton.textContent = "Delete";
        deleteButton.className = "delete-button";

        deleteButton.addEventListener("click", function () {
            deleteStudent(student.rollNumber);
        });

        actionCell.appendChild(updateButton);
        actionCell.appendChild(verifyButton);
        actionCell.appendChild(deleteButton);

        row.appendChild(actionCell);
        studentTableBody.appendChild(row);
    }
}

// Verify or unverify a student
function toggleVerification(rollNumber) {
    const student = findStudent(rollNumber);

    if (student !== null) {
        student.verified = !student.verified;
        refreshDashboard();
    }
}

// Delete a student
function deleteStudent(rollNumber) {
    const confirmation = confirm(
        "Are you sure you want to delete this student?"
    );

    if (!confirmation) {
        return;
    }

    for (let i = 0; i < students.length; i++) {
        if (students[i].rollNumber === rollNumber) {
            students.splice(i, 1);
            break;
        }
    }

    if (editingRollNumber === rollNumber) {
        closeUpdateForm();
    }

    if (searchedRollNumber === rollNumber) {
        searchedRollNumber = null;
        searchMessage.textContent = "";
    }

    refreshDashboard();
}

// Update dashboard statistics
function updateDashboard() {
    let passed = 0;
    let failed = 0;
    let verified = 0;

    for (let i = 0; i < students.length; i++) {
        if (students[i].result === "Passed") {
            passed++;
        } else {
            failed++;
        }

        if (students[i].verified) {
            verified++;
        }
    }

    document.getElementById("totalStudents").textContent = students.length;
    document.getElementById("passedStudents").textContent = passed;
    document.getElementById("failedStudents").textContent = failed;
    document.getElementById("verifiedStudents").textContent = verified;
}

// Refresh ranks, records and dashboard statistics
function refreshDashboard() {
    calculateRanks();
    saveStudents();
    displayStudents();
    updateDashboard();
}

// Load saved records and initialize the dashboard
loadStudents();
refreshDashboard();