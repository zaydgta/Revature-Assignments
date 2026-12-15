export {};

interface Book {
    id: number;
    title: string;
    author: string;
    price: number;
}

// Create Partial utility type
type UpdateBook = Partial<Book>;

// Create original book object
let book: Book = {
    id: 3,
    title: "Great Gatsby",
    author: "Michael",
    price: 24,
}

// Create update object
const priceUpdate : UpdateBook = {
    price: 7,
}

// Display updated details
const updatedBook : Book = {...book, ...priceUpdate};
console.log("Original Book Price: " + book.price);
console.log("Updated Book Price: " + updatedBook.price);