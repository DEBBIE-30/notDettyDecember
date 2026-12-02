import java.util.Scanner;
public class PizzaWahala{
public static void main(String[] args) {
Scanner input = new Scanner(System.in);

        System.out.print("Enter number of people: ");
        int people = input.nextInt();

        System.out.print("Enter pizza type: ");
        String pizzaType = input.next();

        int slices = 0;
        int price = 0;

        switch (pizzaType.toUpperCase()) {

            case "SAPA":
                slices = 4;
                price = 2500;
                break;

            case "SMALL":
                slices = 6;
                price = 2900;
                break;

            case "BIG":
                slices = 8;
                price = 4000;
                break;
            case "ODOGWU":
                slices = 12;
                price = 5200;
                break;
        }
        int boxes = people / slices;

        int leftover = (boxes * slices) - people;

        int totalPrice = boxes * price;

        System.out.println("Number of boxes to buy = " + boxes);
        System.out.println("Leftover slices = " + leftover);
        System.out.println("Total price = " + totalPrice);
    }
}
