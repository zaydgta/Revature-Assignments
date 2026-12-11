function isValidJSON(text) {
    try {
        JSON.parse(text);
        return true;
    } catch (error) {
        console.error(error.message);
        return false;
    }
}

console.log(isValidJSON('{"name": "Asha", "age": 25}'));
console.log(isValidJSON("{'name': 'Asha'}")); // Uses ' instead of "
console.log(isValidJSON('{"name": "Asha", "age": 25,}')); // Extra comma after 25
console.log(isValidJSON('[1, 2, 3]'));
console.log(isValidJSON('{name: "Asha"}')); // name is not in ""