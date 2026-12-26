import java.math.BigInteger;
import java.util.Scanner;

public class PowerFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer base and exponent: ");
        int number = scanner.nextInt();
        int power = scanner.nextInt();

        if (number > 0 && power > 0) {
            BigInteger result = BigInteger.ONE;

            for (int counter = 1; counter <= power; counter++) {
                result = result.multiply(BigInteger.valueOf(number));
            }

            System.out.println(number + " raised to the power " + power + " is " + result);
        } else {
            System.out.println("Both values must be positive integers.");
        }

        scanner.close();
    }
}
