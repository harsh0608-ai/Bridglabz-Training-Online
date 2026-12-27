import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String number = scanner.next();
        boolean negative = number.startsWith("-");
        int start = negative ? 1 : 0;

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

        int[] reversed = new int[digits.length];
        for (int i = 0; i < digits.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }

        System.out.print("Reversed number: ");
        if (negative) {
            System.out.print("-");
        }
        for (int digit : reversed) {
            System.out.print(digit);
        }
        System.out.println();
    }
}
