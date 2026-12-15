export {};

// Declare a tuple
let student: [number, string, number] = [5, "Zayd", 80];

// Display student details
console.log(student);

// Use destructuring
const [id, name, marks] = student;
console.log(`Student ID: ${id}\nStudent Name: ${name}\nMarks: ${marks}`);

// Display name in uppercase
console.log("Student Name in Uppercase: " + name.toUpperCase());

// Error check
//const student = ["Amit", 101, 85];
//console.log(student1)