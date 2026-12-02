function BackToSenderLogistics(number){
let basePay = 5000;
let ridersWage =0;
  if (number <50){
  ridersWage =basePay +(160 * number);
  }
  else if(number >=50 && number <60){
  ridersWage =basePay +(200 * number);
  }
  else if(number >=60 && number <70){
  ridersWage =basePay +(250 * number);
  }
  else{
  ridersWage =basePay +(500 * number);
  }
  return ridersWage;
  }
  const prompt = require("prompt-sync")();
    number =Number(prompt("Input your number of successful deliveries here: "))
  let ridersWageForTheDay = BackToSenderLogistics(number);
  console.log("Your wage for today is " + ridersWageForTheDay);
