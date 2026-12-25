# Student Management System

A student management project featuring Java JDBC, MySQL, a standalone web frontend, TypeScript practice and an Angular single-page frontend.

## Project Structure

| Folder | Purpose |
| --- | --- |
| `angular-frontend/` | Angular single-page application |
| `database/` | Database scripts |
| `Documentation/` | Project and module documentation |
| `Frontend/` | HTML, CSS and JavaScript frontend |
| `java-jdbc/` | Java JDBC database application |
| `typescript/` | TypeScript practice programs |

## Angular Single-Page Frontend

The Angular frontend brings student management sections together on one continuous page.

### Features

- Dashboard summary
- Student registration
- Student search by roll number
- Student records
- Marks management
- Student verification
- Student deletion
- Student rankings
- Sticky header with searchable section navigation
- Smooth scrolling to sections

Student records in the Angular frontend are stored in the browser's localStorage. The Angular frontend is not connected to the Java JDBC application or MySQL database.

### Requirements

- Node.js and npm
- A modern web browser

### Install Dependencies

From the project root:

```powershell
cd .\angular-frontend
npm install
```

### Run the Angular Application

From the `angular-frontend` folder:

```powershell
npm start -- --port 4201
```

Open the following URL in your browser:

http://localhost:4201

### Build the Angular Application

From the `angular-frontend` folder:

```powershell
npm run build
```

### Stop the Development Server

Press `Ctrl + C` in the terminal running the Angular server.

## Java JDBC Module

The Java JDBC module provides a console-based Student Management System using Java and MySQL.

### Features

- Insert student records
- Display all students
- Search students by roll number
- Verify student records
- Update student marks
- Delete student records
- Calculate total marks and percentage
- Display student rankings
- Validate marks

### Requirements

- Java Development Kit (JDK)
- Eclipse IDE or another Java IDE
- MySQL Server
- MySQL Connector/J JDBC driver

### Documentation

For detailed Java JDBC setup and database configuration, refer to:

[Java JDBC Module Documentation](Documentation/Java-JDBC-Module.md)

## Database Module

The `database/` folder contains SQL scripts used for the Student Management System database.

## Standalone Web Frontend

The `Frontend/` folder contains the standalone frontend developed using:

- HTML
- CSS
- JavaScript

This frontend is separate from the Angular application.

## TypeScript Practice

The `typescript/` folder contains TypeScript practice programs and their corresponding JavaScript files.

## Technologies Used

- Java
- JDBC
- MySQL
- HTML5
- CSS3
- JavaScript
- TypeScript
- Angular
- Node.js
- npm
- Git and GitHub

## Current Project Status

The project contains separate implementations of student management functionality using Java JDBC, standalone web technologies and Angular.

The Angular frontend currently uses browser localStorage. Integration with a Java backend and MySQL database is not implemented.

## Author

Shaik Mahaboob Basha

GitHub: https://github.com/smbasha-fsdev