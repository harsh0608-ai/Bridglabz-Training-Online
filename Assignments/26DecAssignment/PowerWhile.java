import java.math.BigInteger;
import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer base and exponent: ");
        int number = scanner.nextInt();
        int power = scanner.nextInt();

        if (number > 0 && power > 0) {
            BigInteger result = BigInteger.ONE;
            int counter = 0;

            while (counter < power) {
                result = result.multiply(BigInteger.valueOf(number));
                counter++;
            }

            System.out.println(number + " raised to the power " + power + " is " + result);
        } else {
            System.out.println("Both values must be positive integers.");
        }

        scanner.close();
    }
}
