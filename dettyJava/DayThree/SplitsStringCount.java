import java.util.Arrays;
public class SplitsStringCount{
public static void main(String[] args){
String text = "I love programming";
String[] words = text.split(" ");

int count = 0;
for (int index = 0; index < words.length; index++) {
    if (words[index].length() > 5) {
        count++;
    }
}
System.out.println("Words longer than 5 letters: " + count);
}
}

