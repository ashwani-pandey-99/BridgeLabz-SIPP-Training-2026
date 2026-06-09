import java.util.Scanner;

public class Bonus {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double salary = input.nextDouble();
        int years = input.nextInt();
        double bonus = years > 5 ? salary * 0.05 : 0.0;

        System.out.println("The bonus amount is " + bonus);
    }
}
