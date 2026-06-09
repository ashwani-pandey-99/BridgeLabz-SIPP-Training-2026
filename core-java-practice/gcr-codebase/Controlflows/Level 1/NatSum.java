import java.util.Scanner;

public class NatSum {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number > 0) {
            int loopSum = 0;
            int counter = 1;
            while (counter <= number) {
                loopSum += counter;
                counter++;
            }

            int formulaSum = number * (number + 1) / 2;
            System.out.println("The sum using while loop is " + loopSum);
            System.out.println("The sum using formula is " + formulaSum);
        } else {
            System.out.println("The number is not a natural number");
        }
    }
}
