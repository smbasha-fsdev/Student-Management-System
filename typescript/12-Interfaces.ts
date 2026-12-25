// Program: Interfaces in TypeScript

export {};

interface Student {
    name: string;
    marks: number;
}

let student: Student = {
    name: "Basha",
    marks: 85
};

console.log("Student Name:", student.name);
console.log("Marks:", student.marks);