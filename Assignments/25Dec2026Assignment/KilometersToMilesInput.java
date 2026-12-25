import java.util.Scanner;

public class KilometersToMilesInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double kilometers = input.nextDouble();
        double kilometersPerMile = 1.6;
        double miles = kilometers / kilometersPerMile;

        System.out.println("The total miles is " + miles + " mile for the given " + kilometers + " km");
        input.close();
    }
}
