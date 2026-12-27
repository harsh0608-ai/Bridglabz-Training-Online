import java.util.Scanner;

public class LargestSecondLargestDigitDynamic {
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

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;
        for (int i = number.length() - 1; i >= start; i--) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temporary = new int[maxDigit];
                System.arraycopy(digits, 0, temporary, 0, digits.length);
                digits = temporary;
            }
            digits[index] = number.charAt(i) - '0';
            index++;
        }

        int largest = -1;
        int secondLargest = -1;
        for (int i = 0; i < index; i++) {
            int digit = digits[i];
            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit < largest && digit > secondLargest) {
                secondLargest = digit;
            }
        }

        System.out.println("Largest digit: " + largest);
        if (secondLargest >= 0) {
            System.out.println("Second-largest digit: " + secondLargest);
        } else {
            System.out.println("Second-largest digit: not available");
        }
    }
}
