public class SecondLargest {

public static int isSecondLargest(int[] array) {
        int largest = array[0];
        for (int index = 1; index < array.length; index++) {
            if (array[index] > largest) {
                largest = array[index];
            }
        }

        int second = array[0];
        for (int indexx = 0; indexx < arr.length; indexx++) {
            if (array[indexx] != largest && array[indexx] > second) {
                second = array[indexx];
            }
        }
        return second;
    }


    public static void main(String[] args) {
        int[] numbers = {4, 9, 2, 7};

        System.out.println(isSecondLargest(numbers));     
    }
}
