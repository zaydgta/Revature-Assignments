const Stock = `{"pen": 10, "book": 3, "bag": 0}`;

let parsedStock = JSON.parse(Stock);

function checkStock(item, qty) {
    return new Promise(function(resolve, reject) {
        setTimeout(function() {
            if (parsedStock[item] >= qty) {
                resolve(`${qty} ${item}(s) available`);
            } else {
                reject(new Error(`Out of stock: ${item}`));
            }
        }, 1000);
    });
}

console.log("Checking stock...");

checkStock("pen", 2)
    .then(function(result) {
        console.log(result);
    })
    .catch(function(error) {
        console.log(error.message);
    })
    .finally(function() {
        console.log("Stock check complete");
    });

checkStock("book", 4)
    .then(function(result) {
        console.log(result);
    })
    .catch(function(error) {
        console.log(error.message);
    })
    .finally(function() {
        console.log("Stock check complete");
    });

checkStock("bag", 1)
    .then(function(result) {
        console.log(result);
    })
    .catch(function(error) {
        console.log(error.message);
    })
    .finally(function() {
        console.log("Stock check complete");
    });

// The messages are printed out in order
