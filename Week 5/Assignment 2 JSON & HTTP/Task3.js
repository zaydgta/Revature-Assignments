const orderJSON = `{"orderId": 1042, "customer": {"name": "Ravi", "city": "Pune"},
  "items": [{"item": "Pen", "price": 20, "qty": 5},
            {"item": "Book", "price": 350, "qty": 2},
            {"item": "Bag", "price": 900, "qty": 1}]}`;

let parsedOrder = JSON.parse(orderJSON);
let parsedItems = parsedOrder.items;

console.log(parsedOrder.customer.name);
console.log(parsedOrder.customer.city);

for (let i = 0; i < parsedItems.length; i++){
    console.log(parsedItems[i].item + " x " + parsedItems[i].qty + " = $"
         + parsedItems[i].price * parsedItems[i].qty);
}

let orderTotal = parsedItems.reduce((sum, n) => sum + n.price * n.qty, 0);
console.log(orderTotal);


parsedOrder.status = "PLACED";
console.log(JSON.stringify(parsedOrder, null, 2));