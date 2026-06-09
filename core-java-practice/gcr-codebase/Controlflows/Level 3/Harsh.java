import java.util.Scanner;

public class Harsh {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int sum = 0;
        int value = number;

        while (value != 0) {
            sum += value % 10;
            value /= 10;
        }

        System.out.println(number % sum == 0 ? "Harshad Number" : "Not a Harshad Number");
    }
}
