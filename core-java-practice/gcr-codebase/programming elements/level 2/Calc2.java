import java.util.Scanner;

public class Calc2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double number1 = input.nextDouble();
        double number2 = input.nextDouble();

        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;
        double division = number1 / number2;

        System.out.printf(
                "The addition, subtraction, multiplication, and division value of 2 numbers are %.2f, %.2f, %.2f, and %.2f",
                addition, subtraction, multiplication, division);
    }
}
