import java.util.Arrays;
public class SplitsString {
public static String[] isSplitString(String text) {
        return text.split(" ");
    }
public static void main(String[] args) {
String[] words = isSplitString("I love programming");
System.out.println(Arrays.toString(words));
    }
}
