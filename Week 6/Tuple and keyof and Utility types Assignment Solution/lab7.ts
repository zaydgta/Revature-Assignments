export {};

interface LibraryItem {
    id: number;
    title: string;
    author: string;
    copies: number;
    isbn?: string;
}

// Derived types: NewItem, ItemUpdate, ItemSummary, CatalogRecord
type NewItem = Omit<LibraryItem, "id">;
type ItemUpdate = Partial<LibraryItem>;
type ItemSummary = Pick<LibraryItem, "title" | "author">;
type req = Required<LibraryItem>;
type CatalogRecord = Readonly<req>;

// Loan tuple type
type Loan = [itemId: number, borrower: string, days: number];

const inventory: LibraryItem[] = [];
let nextId = 1;

// addItem(), updateItem(), getField()
function addItem(item: NewItem) : LibraryItem {
    let newBook: LibraryItem = {id: nextId++, ...item};
    inventory.push(newBook);
    return newBook;
}

function updateItem(id: number, changes: ItemUpdate): LibraryItem | undefined {
    let index = inventory.findIndex((i) => i.id === id);

    if (index === -1){
        return undefined;
    }

    inventory[index] = { ...inventory[index], ...changes };
    return inventory[index];
}

type itemKeys = keyof LibraryItem;
function getField(item: LibraryItem, key: itemKeys){
    return item[key];
}

// Add items and print inventory
addItem({title: "Harry Potter",
    author: "Silverstone",
    copies: 1,
    isbn: "51234"});
    
addItem({title: "Great Gatsby",
    author: "Leonardo",
    copies: 2});

console.log("Inventory:");

for (const item of inventory) {
    const summary: ItemSummary = {
        title: item.title,
        author: item.author
    };

    console.log(`${item.id}. ${summary.title} by ${summary.author} (${getField(item, "copies")} copies)`);
}

// Update copies
let updated = updateItem(2, {copies: 5});
console.log();
console.log(`Updated copies of "${updated?.title}": ${updated?.copies}`);

// Print loans
let loans: Loan[] = [
    [1, "Amit", 14],
    [2, "Priya", 7]
]

console.log();
console.log("Loans:");

for (const [itemId, borrower, days] of loans) {
    const title = inventory.find((i) => i.id === itemId)?.title;
    console.log(`${borrower} borrowed "${title}" for ${days} days`);
}

// Print a read-only catalog record
const item = inventory[1];
const record : CatalogRecord = { ...item, isbn: item.isbn ?? "N/A" }
console.log();

console.log(`Catalog Record: ${record.id} | ${record.title} | ISBN: ${record.isbn}`);