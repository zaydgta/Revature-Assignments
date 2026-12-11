const product = {
    id: "1",
    name: "John",
    price: 500,
    inStock: true,
    tags: [],
    createdOn: new Date(),
    discount: undefined,
    getLabel() {
        return `${this.name}$`;
    }
};

const productString = JSON.stringify(product);
console.log("String version");
console.log(productString);

const parsedProduct = JSON.parse(productString);
console.log("JSON version");
console.log(parsedProduct);

// GetLabel is a function so it doens't have any values to be saved. Discount is undefined without any values so it also got omitted. Date is stored in a special format