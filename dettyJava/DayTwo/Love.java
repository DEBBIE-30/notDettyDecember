import java.util.Scanner;
public class Love{
public static boolean isLove(int numberOne, int numberTwo){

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
public static void main(String[] args){
Scanner input = new Scanner(System.in);

System.out.print("Timmy how many petals are in your flower o?? ");
int numberOne = input.nextInt();
System.out.print("Sarah how many petals are in your flower ?? ");
int numberTwo = input.nextInt();

System.out.print(isLove(numberOne,numberTwo));
}
}
