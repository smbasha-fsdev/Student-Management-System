// Program: Constructors in TypeScript

export {};

class Student {
    name: string;
    marks: number;

    constructor(name: string, marks: number) {
        this.name = name;
        this.marks = marks;
    }

    display(): void {
        console.log("Student Name:", this.name);
        console.log("Marks:", this.marks);
    }
}

let student1: Student = new Student("Basha", 85);
let student2: Student = new Student("Rahul", 90);

student1.display();
student2.display();