import java.util.Scanner;
public class BackToSenderLogistics{
public static int isBackToSenderLogistics(int number){

int basePay = 5000;
int ridersWage =0;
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
public static void main(String[] args){
Scanner input = new Scanner(System.in);

System.out.print("Input your number of successful deliveries here: ");
int number = input.nextInt();

int ridersWageForTheDay =isBackToSenderLogistics(number);
System.out.println("Your wage for today is " + ridersWageForTheDay);
}
}
