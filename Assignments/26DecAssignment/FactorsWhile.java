import java.util.Scanner;

public class FactorsWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            System.out.print("Factors of " + number + " other than itself: ");
            int factor = 1;

            while (factor < number) {
                if (number % factor == 0) {
                    System.out.print(factor + " ");
                }
                factor++;
            }
            System.out.println();
        } else {
            System.out.println("The number must be a positive integer.");
        }

        scanner.close();
    }
}
