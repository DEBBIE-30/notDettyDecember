import java.util.Arrays;
public class ReverseNumber{
public static void main(String[] args){
int[] array = {1, 2, 3, 4, 5};

int left = 0;
int right = array.length - 1;

while (left < right) {
    int temporaryArray = array[left];
    array[left] = array[right];
    array[right] = temporaryArray;
    left++;
    right--;
}

for (int index = 0; index < array.length; index++) {
    System.out.print(array[index] + " ");
}
}
}
