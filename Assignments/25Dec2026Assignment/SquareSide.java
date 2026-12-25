import java.util.Scanner;

public class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double perimeter = input.nextDouble();
        double sidesPerSquare = 4;
        double sideLength = perimeter / sidesPerSquare;

        System.out.println("The length of the side is " + sideLength + " whose perimeter is " + perimeter);
        input.close();
    }
}
