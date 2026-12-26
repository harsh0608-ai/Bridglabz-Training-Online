import java.util.Scanner;

public class HarshadNumberChecker {
    private static final int DIGIT_BASE = 10;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        long remainingNumber = Math.abs((long) number);
        int sumOfDigits = 0;

        while (remainingNumber != 0) {
            sumOfDigits += remainingNumber % DIGIT_BASE;
            remainingNumber /= DIGIT_BASE;
        }

        if (number != 0 && number % sumOfDigits == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not a Harshad Number");
        }

        scanner.close();
    }
}
