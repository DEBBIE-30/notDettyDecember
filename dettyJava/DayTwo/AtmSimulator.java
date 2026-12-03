import java.util.Scanner;
public class AtmSimulator{
public static void main(String[] args){
Scanner input = new Scanner(System.in);

int balance = 1000;
int option = 0;


while(option !=4){
System.out.println("""
...................Welcome to Q-Banks.........................
1.Deposit
2.Withdraw
3.Check balance
4.Exit
..............................................................
""");
System.out.println("Select one option: ");
option =input.nextInt();

switch  (option){
case 1:
System.out.println("How much are you depositing today?");
int deposit =input.nextInt(); 
balance = balance + deposit;
break;
case 2:
System.out.println("How much are you withdrawing today?");
int withdrawal =input.nextInt(); 
  if (withdrawal < balance){
  balance = balance - withdrawal;
  }
  else{
  System.out.println("Insufficient funds");
  }
break;
case 3:
System.out.println("Your balance is " + balance);
break;
}


}
}
}
