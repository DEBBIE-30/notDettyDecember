import java.util.Scanner;
public class IndexOfAGivenValue{
public static void main(String[] args){

int [] array = {1,6,7,3,4,8};
int givenValue = 5;
boolean found = false;

for(int index =0; index <array.length; index++){
	if(array[index] ==givenValue){
	System.out.printf("Your given value was at index %d ",index);
	found = true;
	}
}
if(!found){
System.out.print("-1");
}
}
}
