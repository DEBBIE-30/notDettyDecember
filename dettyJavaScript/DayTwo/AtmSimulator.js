const prompt =require("prompt-sync")();
let balance = 1000;
let option = 0;


while(option !=4){
console.log(`
...................Welcome to Q-Banks.........................
1.Deposit
2.Withdraw
3.Check balance
4.Exit
..............................................................
`);

option =Number(prompt("Select one option: "));

switch  (option){
case 1:
deposit =Number(prompt("How much are you depositing today? ")); 
balance = balance + deposit;
break;

case 2:
withdrawal =Number(prompt("How much are you withdrawing today? "));

  if (withdrawal < balance){
  balance = balance - withdrawal;
  }
  else{
  console.log("Insufficient funds");
  }
break;
case 3:
console.log("Your balance is " + balance);
break;
}


}

