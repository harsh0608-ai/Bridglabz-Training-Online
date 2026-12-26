import java.util.Scanner;

public class PrimeNumberChecker {
    private static final int FIRST_PRIME_NUMBER = 2;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        boolean isPrime = number >= FIRST_PRIME_NUMBER;

        for (int divisor = FIRST_PRIME_NUMBER; isPrime && divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }

        scanner.close();
    }
}
