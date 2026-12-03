const prompt =require("prompt-sync")();
let number =30;
let guessedNumber =0;

while(guessedNumber !=30){
guessedNumber =Number(prompt("Guess the number I picked: "));

if(guessedNumber <30){
console.log("Too low! try again. ");
}
else if (guessedNumber >30){
console.log("Too high! try again. ");
}
else{
console.log("Hehe...you got it. ");
}
}

