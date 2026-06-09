import java.util.Scanner;

public class Mul {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        for (int value = 100; value >= 1; value--) {
            if (value % number == 0) {
                System.out.println(value);
            }
        }
    }
}
