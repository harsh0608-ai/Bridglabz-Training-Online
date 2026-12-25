import java.util.Scanner;

public class DistanceConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double distanceInFeet = input.nextDouble();
        double feetPerYard = 3;
        double yardsPerMile = 1760;
        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;

        System.out.println("The distance is " + distanceInYards + " yards and "
                + distanceInMiles + " miles");
        input.close();
    }
}
