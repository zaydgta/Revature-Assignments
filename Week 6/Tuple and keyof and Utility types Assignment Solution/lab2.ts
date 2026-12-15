export {};

interface Product {
    id: number;
    name: string;
    price: number;
    category: string;
}

// Create ProductKeys using keyof
type ProductKeys = keyof Product;

// Create product object
const gamingConsole: Product = {
    id: 7,
    name: "PS5",
    price: 700,
    category: "Gaming",
}

// Create displayProductProperty() function
function displayProductProperty(product: Product, property: ProductKeys){
    console.log("Product Property: " + property);
    console.log("Value: " + product[property]);
}

// Call the function
displayProductProperty(gamingConsole, "name");
console.log();
displayProductProperty(gamingConsole, "price");

// Error check
//displayProductProperty(laptop, "brand");