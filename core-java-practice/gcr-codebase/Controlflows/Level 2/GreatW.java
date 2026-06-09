import java.util.Scanner;

public class GreatW {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int greatestFactor = 1;
        int factor = number - 1;

        while (factor >= 1) {
            if (number % factor == 0) {
                greatestFactor = factor;
                break;
            }
            factor--;
        }

        System.out.println(greatestFactor);
    }
}
