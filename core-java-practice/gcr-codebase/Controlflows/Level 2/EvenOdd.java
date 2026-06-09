import java.util.Scanner;

public class EvenOdd {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a natural number");
            return;
        }

        for (int value = 1; value <= number; value++) {
            if (value % 2 == 0) {
                System.out.println(value + " is even");
            } else {
                System.out.println(value + " is odd");
            }
        }
    }
}
