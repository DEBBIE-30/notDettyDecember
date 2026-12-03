public class CountNegatives {
public static int isCountNegatives(int[] array) {
    int count = 0;
    for (int index = 0; index < array.length; index++) {
        if (array[index] < 0) {
            count++;
        }
    }
    return count;
}

public static void main(String[] args) {
int[] numbers = {3, -1, -5, 8, -2};
System.out.println(iscountNegatives(numbers));
}
}
