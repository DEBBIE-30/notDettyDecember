const prompt = require("prompt-sync")();
let numberArray = [];
let number = 0;
let counter = 0;
while (number != 22){
    number = Number(prompt('Enter a number: '));
    if (number >1 and number <=15){
        numberArray += [number];
        counter +=1;
        }
    else if (number !=22){
        console.log('invalid input');
        }
        }
        
for(let index = 0;index<numberArray.length;index++){
	let star = "";
	for(let asterisks = 1;asterisks<=numberArray[index];asterisks++){
	star += "* ";
	}
	console.log(star);
}
