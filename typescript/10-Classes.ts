// Program: Classes in TypeScript

export {};

class Student {
    name: string = "Basha";

    display(): void {
        console.log("Student Name:", this.name);
    }
}

let student: Student = new Student();

student.display();