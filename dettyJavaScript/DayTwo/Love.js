function Love(numberOne,numberTwo){
if(numberOne %2 ==0 && numberTwo %2 !=0){
return true;
}
else if(numberOne %2 !=0 && numberTwo %2 ==0){
return true;
}
else{
return false;
}
}

const prompt =require("prompt-sync")();
numberOne =Number(prompt("Timmy how many petals are in your flower o?? "));

numberTwo =Number(prompt("Sarah how many petals are in your flower ?? "));

console.log(Love(numberOne,numberTwo));
