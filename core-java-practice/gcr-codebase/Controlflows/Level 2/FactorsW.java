import java.util.Scanner;

public class FactorsW {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int factor = 1;

        while (factor <= number) {
            if (number % factor == 0) {
                System.out.println(factor);
            }
            factor++;
        }
    }
}
