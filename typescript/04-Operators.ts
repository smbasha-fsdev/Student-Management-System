// Program: Operators in TypeScript

export {};

// Arithmetic operators
let firstNumber: number = 20;
let secondNumber: number = 5;

console.log("Addition:", firstNumber + secondNumber);
console.log("Subtraction:", firstNumber - secondNumber);
console.log("Multiplication:", firstNumber * secondNumber);
console.log("Division:", firstNumber / secondNumber);
console.log("Remainder:", firstNumber % secondNumber);

// Comparison operators
console.log("Greater than:", firstNumber > secondNumber);
console.log("Equal to:", firstNumber === secondNumber);

// Logical operators
let marks: number = 85;
let isVerified: boolean = true;

console.log("AND:", marks >= 40 && isVerified);
console.log("OR:", marks >= 90 || isVerified);
console.log("NOT:", !isVerified);

// Assignment operator
marks += 5;

console.log("Updated Marks:", marks);