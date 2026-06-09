import java.util.Scanner;

public class DoubleOp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();

        double first = a + b * c;
        double second = a * b + c;
        double third = c + a / b;
        double fourth = a % b + c;

        System.out.printf("The results of Double Operations are %.2f, %.2f, %.2f, and %.2f",
                first, second, third, fourth);
    }
}
