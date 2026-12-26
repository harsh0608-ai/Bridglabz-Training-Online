import java.util.Scanner;

public class ArmstrongNumberChecker {
    private static final int DIGIT_BASE = 10;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int number = scanner.nextInt();
        int originalNumber = number;
        int sum = 0;

        if (number >= 0) {
            while (originalNumber != 0) {
                int digit = originalNumber % DIGIT_BASE;
                sum += digit * digit * digit;
                originalNumber /= DIGIT_BASE;
            }

            if (sum == number) {
                System.out.println(number + " is an Armstrong number.");
            } else {
                System.out.println(number + " is not an Armstrong number.");
            }
        } else {
            System.out.println("The number must be non-negative.");
        }

        scanner.close();
    }
}
