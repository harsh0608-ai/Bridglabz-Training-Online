import java.util.Scanner;

public class DigitCounter {
    private static final int DIGIT_BASE = 10;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        long remainingNumber = Math.abs((long) number);
        int count = 0;

        if (remainingNumber == 0) {
            count = 1;
        } else {
            while (remainingNumber != 0) {
                remainingNumber /= DIGIT_BASE;
                count++;
            }
        }

        System.out.println("Number of digits: " + count);
        scanner.close();
    }
}
