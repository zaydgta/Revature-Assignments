// Callback functions
function addition(a, b) {
    console.log("addition called");
    return a + b;
}

function subtraction(a, b) {
    console.log("subtraction called");
    return a - b;
}

function multiplication(a, b) {
    console.log("multiplication called");
    return a * b;
}

function division(a, b) {
    console.log("division called");
    return a / b;
}

// Higher-order function accepts a callback function as parameter
function calculate(a, b, operation) {
    return operation(a, b);
}

// Higher-order function that runs every callback
function calculateAll(a, b) {
    console.log(`Numbers used are ${a} and ${b}`);
    console.log(calculate(a, b, addition));
    console.log(calculate(a, b, subtraction));
    console.log(calculate(a, b, multiplication));
    console.log(calculate(a, b, division));
    console.log();
}

calculateAll(100, 5);
calculateAll(200, 1);