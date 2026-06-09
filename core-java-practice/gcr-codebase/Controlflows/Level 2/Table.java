import java.util.Scanner;

public class Table {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        for (int multiplier = 6; multiplier <= 9; multiplier++) {
            System.out.println(number + " * " + multiplier + " = " + (number * multiplier));
        }
    }
}
