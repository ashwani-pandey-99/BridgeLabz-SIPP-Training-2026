import java.util.Scanner;

public class Abun {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int sum = 0;

        for (int divisor = 1; divisor < number; divisor++) {
            if (number % divisor == 0) {
                sum += divisor;
            }
        }

        System.out.println(sum > number ? "Abundant Number" : "Not an Abundant Number");
    }
}
