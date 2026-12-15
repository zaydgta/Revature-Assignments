export {};

interface Vehicle {
    id?: number;
    brand?: string;
    model?: string;
}

// Use Required
type reqCar = Required<Vehicle>;

// Use Readonly
type readonlyCar = Readonly<reqCar>;

// Create vehicle object
let car1 : readonlyCar = {
    id: 101,
    brand: "Toyota",
    model: "Innova"
};

// Display vehicle details
console.log(`Vehicle ID: ${car1.id}`);
console.log(`Vehicle Brand: ${car1.brand}`);
console.log(`Vehicle Model: ${car1.model}`);

// Try modifying vehicle brand
//car1.brand = "Honda";