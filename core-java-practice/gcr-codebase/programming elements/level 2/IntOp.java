import java.util.Scanner;

public class IntOp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        int first = a + b * c;
        int second = a * b + c;
        int third = c + a / b;
        int fourth = a % b + c;

        System.out.printf("The results of Int Operations are %d, %d, %d, and %d",
                first, second, third, fourth);
    }
}
