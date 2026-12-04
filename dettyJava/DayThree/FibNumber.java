import java.util.Scanner;
public class FibNumber{
public static void main(String[] args){

int number =0;
int numberr = 1;

while(number <100){
System.out.print(number + " ");
int sum = number + numberr;
number = numberr;
numberr = sum;
}
}
}
