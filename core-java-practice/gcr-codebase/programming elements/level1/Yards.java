import java.util.Scanner;

public class Yards {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double distanceInFeet = input.nextDouble();
        double distanceInYards = distanceInFeet / 3.0;
        double distanceInMiles = distanceInYards / 1760.0;

        System.out.printf(
                "The distance in yards is %.2f and miles is %.5f for the distance provided in feet",
                distanceInYards, distanceInMiles);
    }
}
