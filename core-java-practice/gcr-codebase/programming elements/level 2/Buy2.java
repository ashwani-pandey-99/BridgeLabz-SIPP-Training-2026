import java.util.Scanner;

public class Buy2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double unitPrice = input.nextDouble();
        int quantity = input.nextInt();
        double totalPrice = unitPrice * quantity;

        System.out.printf(
                "The total purchase price is INR %.2f if the quantity %d and unit price is INR %.2f",
                totalPrice, quantity, unitPrice);
    }
}
