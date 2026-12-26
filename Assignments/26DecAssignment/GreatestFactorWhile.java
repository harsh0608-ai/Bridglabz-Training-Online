import java.util.Scanner;

public class GreatestFactorWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            int greatestFactor = 1;
            int factor = number - 1;

            while (factor >= 1) {
                if (number % factor == 0) {
                    greatestFactor = factor;
                    break;
                }
                factor--;
            }

            System.out.println("Greatest factor of " + number + " beside itself is " + greatestFactor);
        } else {
            System.out.println("The number must be a positive integer.");
        }

        scanner.close();
    }
}
