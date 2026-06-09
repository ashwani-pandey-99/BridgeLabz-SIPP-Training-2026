import java.util.Scanner;

public class Fizz {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive integer");
            return;
        }

        for (int value = 1; value <= number; value++) {
            if (value % 15 == 0) {
                System.out.println("FizzBuzz");
            } else if (value % 3 == 0) {
                System.out.println("Fizz");
            } else if (value % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(value);
            }
        }
    }
}
