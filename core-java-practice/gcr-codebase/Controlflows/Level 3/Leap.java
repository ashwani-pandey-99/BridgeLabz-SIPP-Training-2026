import java.util.Scanner;

public class Leap {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int year = input.nextInt();
        boolean leapYear = year >= 1582
                && ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0);

        System.out.println(leapYear ? "Year is a Leap Year" : "Year is not a Leap Year");
    }
}
