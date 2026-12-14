export {};

//Task 1
enum Direction{
    Up,
    Down,
    Left,
    Right
}

console.log(Object.values(Direction).filter(value => typeof value === "number"));

//Task 2
enum Priority{
    Low = 1,
    Medium,
    High
}

enum HttpStatus{
    OK = 200,
    NotFound = 404,
    ServerError = 500
}

console.log(Object.values(Priority).filter(value => typeof value === "number"));
console.log(HttpStatus.NotFound);

//Task 3
console.log(Direction[2]);
console.log("Saved value 3 means: " + Priority[3]);

//Task 4
function isUrgent(priority: Priority): boolean {
    return priority >= Priority.High;
}

console.log(isUrgent(Priority.Low));
console.log(isUrgent(Priority.High));

//Task 5
enum OrderStatus{
    Pending = "PENDING",
    Shipped = "SHIPPED",
    Delivered = "DELIVERED"
}

var status = OrderStatus.Pending;
status = OrderStatus.Shipped;

console.log(status);
status = "SHIPPED";

//Task 6
function getMessage(s: OrderStatus): string {
    
    switch (s){
        case OrderStatus.Pending:
            return "Your order is being prepared";
        case OrderStatus.Shipped:
            return "Your order is on the way";
        case OrderStatus.Delivered:
            return "Your order has arrived";
        default:
            console.log("None of the options");
    }
}

console.log(getMessage(OrderStatus.Shipped));

//Task 7
console.log(Object.values(OrderStatus).filter(value => typeof value === "string"));
console.log(Object.keys(Direction));
console.log(Object.keys(Direction).filter(key => isNaN(Number(key))));

//Task 8
function toOrderStatus(input: string): OrderStatus | undefined {
    
    if (Object.values(OrderStatus).includes(input as OrderStatus)){
        return input as OrderStatus;
    }
    
    return undefined;
}

console.log(toOrderStatus("DELIVERED"));
console.log(toOrderStatus("LOST"));