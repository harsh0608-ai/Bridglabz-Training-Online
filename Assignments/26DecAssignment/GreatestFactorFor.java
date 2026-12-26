import java.util.Scanner;

public class GreatestFactorFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            int greatestFactor = 1;

            for (int factor = number - 1; factor >= 1; factor--) {
                if (number % factor == 0) {
                    greatestFactor = factor;
                    break;
                }
            }

            System.out.println("Greatest factor of " + number + " beside itself is " + greatestFactor);
        } else {
            System.out.println("The number must be a positive integer.");
        }

        scanner.close();
    }
}
