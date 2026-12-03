import java.util.Scanner;
public class GuessingGame{
public static void main(String[] args){
Scanner input = new Scanner(System.in);

int number =30;
int guessedNumber =0;

while(guessedNumber !=30){
System.out.print("Guess the number I picked: ");
guessedNumber =input.nextInt();
if(guessedNumber <30){
System.out.println("Too low! try again. ");
}
else if (guessedNumber >30){
System.out.println("Too high! try again. ");
}
else{
System.out.println("Hehe...you got it. ");
}
}

}
}
