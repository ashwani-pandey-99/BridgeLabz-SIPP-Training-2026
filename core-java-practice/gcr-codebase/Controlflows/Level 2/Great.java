import java.util.Scanner;

public class Great {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int greatestFactor = 1;

        for (int factor = number - 1; factor >= 1; factor--) {
            if (number % factor == 0) {
                greatestFactor = factor;
                break;
            }
        }

        System.out.println(greatestFactor);
    }
}
