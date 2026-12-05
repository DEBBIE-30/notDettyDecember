import java.util.Scanner;
public class EvenCharacters{
public static void main(String[] args){

char [] characters = {'D','E','B','O','R','A','H'};

for(int index =0; index < characters.length; index++){
  if (index %2 ==0){
  System.out.print(characters[index] + " ");
  }
}
}
}
