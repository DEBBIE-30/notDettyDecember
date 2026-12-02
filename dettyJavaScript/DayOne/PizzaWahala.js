let people = Number(prompt("Enter number of people:"));

let pizzaType = prompt("Enter pizza type:");

let slices = 0;
let price = 0;

switch (pizzaType){

    case "Sapa":
        slices = 4;
        price = 2500;
        break;

    case "Small":
        slices = 6;
        price = 2900;
        break;

    case "Big":
        slices = 8;
        price = 4000;
        break;

    case "Odogwu":
        slices = 12;
        price = 5200;
        break;

    default:
        console.log("Invalid pizza type!");
}
if (slices > 0) {

    let boxes = people / slices;

    let leftover = (boxes * slices) - people;

    let totalPrice = boxes * price;

    console.log("Number of boxes to buy = " + boxes);
    console.log("Leftover slices = " + leftover);
    console.log("Total price = " + totalPrice);
}
