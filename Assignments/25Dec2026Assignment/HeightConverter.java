import java.util.Scanner;

public class HeightConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double heightCentimeters = input.nextDouble();
        double centimetersPerInch = 2.54;
        double inchesPerFoot = 12;
        double totalInches = heightCentimeters / centimetersPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double remainingInches = totalInches - feet * inchesPerFoot;

        System.out.println("Your Height in cm is " + heightCentimeters
                + " while in feet is " + feet + " and inches is " + remainingInches);
        input.close();
    }
}
