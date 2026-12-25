import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double baseInches = input.nextDouble();
        double heightInches = input.nextDouble();
        double centimetersPerInch = 2.54;
        double areaSquareInches = 0.5 * baseInches * heightInches;
        double areaSquareCentimeters = areaSquareInches * centimetersPerInch * centimetersPerInch;

        System.out.println("The triangle area is " + areaSquareInches + " square inches and "
                + areaSquareCentimeters + " square centimeters");
        input.close();
    }
}
