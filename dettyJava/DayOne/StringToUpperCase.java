import java.util.Scanner;
public class StringToUpperCase{
public static String isStringToUpperCase(String text){

String upperCase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
String lowerCase = "abcdefghijklmnopqrstuvwxyz";
String result = "";

for(int index =0; index < text.length(); index++){
	for(int indexLowerCase =0; indexLowerCase < lowerCase.length(); indexLowerCase++){
		for(int indexUpperCase =0; indexUpperCase < upperCase.length(); indexUpperCase++){

			if(text.charAt(index) ==upperCase.charAt(indexLowerCase) ){
			result = result + text.charAt(index);
			}
			else if(text.charAt(index) ==lowerCase.charAt(indexLowerCase)){
			result = result + upperCase.charAt(indexLowerCase);
			}
			break;
		}
		}
		if(text.charAt(index) == ' '){
		result = result +' ';                                                                                                                                                         
    }
}
return result;
}

public static void main (String[] args){
Scanner input = new Scanner(System.in);

System.out.print("Enter text string: ");
String text =input.nextLine();

String resultUpper =isStringToUpperCase(text);
System.out.println(resultUpper);

}
}
