import java.util.Scanner;

public class ForDown {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int counter = input.nextInt();

        for (int value = counter; value >= 1; value--) {
            System.out.println(value);
        }
    }
}
