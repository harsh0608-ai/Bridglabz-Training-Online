import java.math.BigInteger;
import java.util.Scanner;

public class FactorialWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            BigInteger factorial = BigInteger.ONE;
            int counter = 1;

            while (counter <= number) {
                factorial = factorial.multiply(BigInteger.valueOf(counter));
                counter++;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("The number must be a positive integer.");
        }

        scanner.close();
    }
}
