import java.util.Scanner;
public class PrimeNumbers{
public static void main(String[] args){
Scanner input = new Scanner(System.in);

System.out.print("Enter a number: " );
int number = input.nextInt();
int count =0;

for(int index =2; index < number; index++){
if (number%index ==0){
count +=1;
}
}
if (count ==0){
System.out.println(number + " is a prime number." );
System.out.println("The prime numbers between 1 and " + number + " is: " );
for(int numberr = 2; numberr < number; numberr++){
int isPrime =0;
for(int indexx = 2; indexx < numberr; indexx++){
if ( numberr % indexx ==0){
isPrime+=1;
}
}
if ( isPrime ==0){
System.out.print(numberr + " ");

}
}
}
else{
System.out.print(number + " is not a prime number."  );
}
}
}
