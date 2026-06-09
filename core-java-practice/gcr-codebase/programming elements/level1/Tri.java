import java.util.Scanner;

public class Tri {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double base = input.nextDouble();
        double height = input.nextDouble();
        double area = 0.5 * base * height;

        System.out.printf("The area of the triangle is %.2f square units", area);
    }
}
