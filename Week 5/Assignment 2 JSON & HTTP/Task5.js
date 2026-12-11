const userCarts = {
    1: [
        { name: "Book", price: 12.5, quantity: 2 },
        { name: "Pen", price: 1.5, quantity: 3 }
    ]
};

function login(username) {
    return new Promise(function(resolve, reject) {
        setTimeout(function() {
            if (typeof username !== "string" || username.trim() === "") {
                reject(new Error("Username is empty."));
            } else {
                resolve({ id: 1, name: username });
            }
        }, 500);
    });
}

function getCart(user) {
    return new Promise(function(resolve) {
        setTimeout(function() {
            resolve(userCarts[user.id] || []);
        }, 500);
    });
}

function placeOrder(cart) {
    return new Promise(function(resolve) {
        setTimeout(function() {
            const itemCount = cart.reduce(function(count, item) {
                return count + item.quantity;
            }, 0);
            const total = cart.reduce(function(sum, item) {
                return sum + item.price * item.quantity;
            }, 0);

            resolve(`Receipt: ${itemCount} items, total $${total.toFixed(2)}`);
        }, 500);
    });
}

function checkout(username) {
    const checkoutName = username || "(empty username)";
    console.log(`[${checkoutName}] Starting checkout`);

    login(username)
        .then(function(user) {
            console.log(`[${checkoutName}] Logged in; getting cart...`);
            return getCart(user);
        })
        .then(function(cart) {
            console.log(`[${checkoutName}] Placing order...`);
            return placeOrder(cart);
        })
        .then(function(receipt) {
            console.log(`[${checkoutName}] ${receipt}`);
        })
        .catch(function(error) {
            console.log(`[${checkoutName}] ${error.message}`);
        });
}

checkout("Maya");
checkout("");