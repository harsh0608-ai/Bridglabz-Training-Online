import java.util.Scanner;

public class TriangularParkRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();
        double parkPerimeter = side1 + side2 + side3;
        double requiredDistance = 5000;
        int numberOfRounds = (int) Math.ceil(requiredDistance / parkPerimeter);

        System.out.println("The total number of rounds the athlete will run is " + numberOfRounds
                + " to complete 5 km");
        input.close();
    }
}
