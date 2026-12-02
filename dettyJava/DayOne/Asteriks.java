import java.util.Scanner;
public class Asteriks{
public static void main (String[] args){
Scanner input = new Scanner(System.in);

int counter= 0;
int number =0;
String star = "";

while(number != 22){
System.out.print("Enter any number between 1 and 15: ");
number = input.nextInt();
if (number >1 && number <15){ 
counter +=1;
for(int numAsteriks =0; numAsteriks <number; numAsteriks++){
star += "* ";
}
star += "\n";
}
else{
System.out.println("Invalid input");
continue;
}
}
System.out.println(star);
}
}
