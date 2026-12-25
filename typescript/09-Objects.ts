// Program: Objects in TypeScript

export {};

let student: {
    name: string;
    rollNumber: number;
    marks: number;
    isVerified: boolean;
} = {
    name: "Basha",
    rollNumber: 101,
    marks: 85,
    isVerified: true
};

console.log("Student Name:", student.name);
console.log("Roll Number:", student.rollNumber);
console.log("Marks:", student.marks);
console.log("Verified:", student.isVerified);