// Callback functions
function addition(a, b) {
    return a + b;
}

function subtraction(a, b) {
    return a - b;
}

function multiplication(a, b) {
    return a * b;
}

function division(a, b) {
    if (b === 0) {
        return "Cannot divide by zero";
    }

    return a / b;
}

// Higher-order function accepts a callback function as parameter
function calculate(a, b, operation) {
    return operation(a, b);
}

// Higher-order function that runs every callback
function calculateAll(a, b) {
    console.log("Addition:", calculate(a, b, addition));
    console.log("Subtraction:", calculate(a, b, subtraction));
    console.log("Multiplication:", calculate(a, b, multiplication));
    console.log("Division:", calculate(a, b, division));
}

calculateAll(100, 5);