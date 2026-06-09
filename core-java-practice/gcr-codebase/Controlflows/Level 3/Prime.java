import java.util.Scanner;

public class Prime {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        boolean prime = number > 1;

        for (int divisor = 2; divisor < number && prime; divisor++) {
            if (number % divisor == 0) {
                prime = false;
            }
        }

        System.out.println(prime ? "Prime Number" : "Not a Prime Number");
    }
}
