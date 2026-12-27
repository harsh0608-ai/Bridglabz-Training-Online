import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String number = scanner.next();
        int start = number.startsWith("-") ? 1 : 0;

        if (start == number.length()) {
            System.out.println("Invalid number");
            return;
        }
        for (int i = start; i < number.length(); i++) {
            if (number.charAt(i) < '0' || number.charAt(i) > '9') {
                System.out.println("Invalid number");
                return;
            }
        }

        int[] digits = new int[number.length() - start];
        for (int i = 0; i < digits.length; i++) {
            digits[i] = number.charAt(start + i) - '0';
        }

        int[] frequency = new int[10];
        for (int digit : digits) {
            frequency[digit]++;
        }

        for (int i = 0; i < frequency.length; i++) {
            System.out.println(i + ": " + frequency[i]);
        }
    }
}
