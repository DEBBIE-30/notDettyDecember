const prompt = require("prompt-sync")();

let number = prompt("Enter number: ");
let counter = 0;

for (let index = 1;index <= number; index++) {
    if (number % index === 0) {
        counter++;
    }
}

if (counter === 2) {
    console.log("It is a prime number");
    console.log("The prime numbers from 1 to " + number + " are:");
    for (let counterr = 1; counterr <= number; counterr++) {
        counter = 0;
        for (let indexx = 1; indexx <= counter; indexx++) {
            if (counterr % indexx === 0) {
                counter++;
            }
        }
        if (counter === 2) {
            console.log(counterr);
        }
    }
} else {
    console.log("It is not a prime number");
}
