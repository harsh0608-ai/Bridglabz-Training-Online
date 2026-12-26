import java.util.Scanner;

public class AbundantNumberChecker {
    private static final int FIRST_PROPER_DIVISOR = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();
        long sumOfProperDivisors = 0;

        if (number > 0) {
            for (int divisor = FIRST_PROPER_DIVISOR; divisor < number; divisor++) {
                if (number % divisor == 0) {
                    sumOfProperDivisors += divisor;
                }
            }

            if (sumOfProperDivisors > number) {
                System.out.println("Abundant Number");
            } else {
                System.out.println("Not an Abundant Number");
            }
        } else {
            System.out.println("The number must be a positive integer.");
        }

        scanner.close();
    }
}
