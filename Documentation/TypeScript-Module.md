# Student Management System — TypeScript Module

## 1. Module Overview

This module contains TypeScript practice programs developed to strengthen programming fundamentals, static typing, object-oriented programming, and reusable code structures.

The module covers 13 foundational TypeScript topics as preparation for Angular development.

## 2. Technologies Used

- TypeScript
- JavaScript
- Node.js
- npm
- TypeScript Compiler (tsc)
- Visual Studio Code
- PowerShell

## 3. Completed TypeScript Topics

| No. | Topic | Source File |
|---|---|---|
| 01 | Introduction | 01-Introduction.ts |
| 02 | Variables | 02-Variables.ts |
| 03 | Data Types | 03-Data-Types.ts |
| 04 | Operators | 04-Operators.ts |
| 05 | Conditions | 05-Conditions.ts |
| 06 | Loops | 06-Loops.ts |
| 07 | Functions | 07-Functions.ts |
| 08 | Arrays | 08-Arrays.ts |
| 09 | Objects | 09-Objects.ts |
| 10 | Classes | 10-Classes.ts |
| 11 | Constructors | 11-Constructors.ts |
| 12 | Interfaces | 12-Interfaces.ts |
| 13 | Basic Type Annotations | 13-Basic-Type-Annotations.ts |

## 4. Folder Structure

```text
Student-Management-System/
├── .gitignore
├── Documentation/
│   └── TypeScript-Module.md
└── typescript/
    ├── 01-Introduction.ts
    ├── 02-Variables.ts
    ├── 03-Data-Types.ts
    ├── 04-Operators.ts
    ├── 05-Conditions.ts
    ├── 06-Loops.ts
    ├── 07-Functions.ts
    ├── 08-Arrays.ts
    ├── 09-Objects.ts
    ├── 10-Classes.ts
    ├── 11-Constructors.ts
    ├── 12-Interfaces.ts
    └── 13-Basic-Type-Annotations.ts
```

## 5. Prerequisites

Install the following software before running the programs:

- Node.js
- npm
- TypeScript Compiler
- Visual Studio Code (optional)

### Verify Installation

```powershell
node --version
npm --version
tsc --version
```

### Development Environment

| Tool | Version Used |
|---|---|
| Node.js | 26.13.1 |
| npm | 11.20.0 |
| TypeScript | 6.0.3 |

## 6. TypeScript Installation

To install the TypeScript compiler globally:

```powershell
npm install -g typescript
```

Verify the installation:

```powershell
tsc --version
```

## 7. How to Compile and Run a Program

Open PowerShell from the project root directory.

### Step 1: Navigate to the TypeScript Folder

```powershell
cd .\typescript
```

### Step 2: Compile the TypeScript Program

```powershell
tsc .\01-Introduction.ts
```

The compiler generates the corresponding JavaScript file:

```text
01-Introduction.js
```

### Step 3: Execute the JavaScript File

```powershell
node .\01-Introduction.js
```

### Step 4: Compile and Run Other Programs

Example:

```powershell
tsc .\02-Variables.ts
node .\02-Variables.js
```

Follow the same process for the remaining TypeScript programs.

## 8. TypeScript Module Scope

Each TypeScript practice file uses:

```typescript
export {};
```

This marks the file as a module and prevents top-level declarations in separate practice files from conflicting when TypeScript processes them together.

## 9. TypeScript Compilation

TypeScript source files use the `.ts` extension.

The TypeScript compiler converts TypeScript code into JavaScript code.

```text
TypeScript Source File (.ts)
           |
           v
TypeScript Compiler (tsc)
           |
           v
Generated JavaScript File (.js)
           |
           v
Node.js Execution
           |
           v
Console Output
```

## 10. Git Ignore Configuration

The generated JavaScript files inside the `typescript` folder are excluded from Git.

The root `.gitignore` contains:

```gitignore
# Ignore compiled JavaScript files generated from TypeScript
/typescript/*.js
```

This rule:

- Keeps TypeScript source files tracked by Git.
- Excludes generated JavaScript files from the TypeScript folder.
- Does not exclude JavaScript files from the Frontend folder.
- Allows generated JavaScript files to remain available locally.

## 11. Testing and Verification

All 13 TypeScript practice programs were compiled and executed individually using the TypeScript compiler and Node.js.

| Verification | Status |
|---|---|
| TypeScript compiler installation | Completed |
| TypeScript source files | 13 |
| JavaScript compilation | Completed |
| Individual program execution | Completed |
| Generated JavaScript exclusion | Configured |
| GitHub source code upload | Completed |

## 12. Project Integration Status

The TypeScript module currently contains standalone practice programs.

It provides foundational knowledge for future Angular development.

The TypeScript programs are not currently connected to the Java JDBC module or the MySQL database.

## 13. Learning Outcomes

- Understand TypeScript syntax and its relationship with JavaScript.
- Work with variables and data types.
- Apply operators, conditions, and loops.
- Create reusable functions.
- Work with arrays and objects.
- Understand classes and constructors.
- Define structures using interfaces.
- Apply basic type annotations.
- Compile TypeScript into JavaScript.
- Execute compiled programs using Node.js.

## 14. Current Module Status

**Completed:** All 13 planned foundational TypeScript topics.

**Next learning stage:** Angular fundamentals.