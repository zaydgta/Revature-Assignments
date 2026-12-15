export {};

interface Customer {
    id: number;
    name: string;
    email: string;
    password: string;
}

// Use Pick
type pick = Pick<Customer, "name" | "email">;

// Use Omit
type omit = Omit<Customer, "password">;

// Create objects
let customer1 : pick = {
    name: "Priya",
    email: "priya@gmail.com",
};

let customer2: omit = {
    id: 101,
    name: "Priya",
    email: "priya@gmail.com",
};

// Display details
console.log("Customer Contact Information");
console.log("Name: " + customer1.name);
console.log("Email: " + customer1.email);
console.log();

console.log("Customer Public Information");
console.log("ID: " + customer2.id);
console.log("Name: " + customer2.name);
console.log("Email: " + customer2.email);