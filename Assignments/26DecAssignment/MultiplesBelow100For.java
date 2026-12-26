import java.util.Scanner;

public class MultiplesBelow100For {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer less than 100: ");
        int number = scanner.nextInt();

        if (number > 0 && number < 100) {
            System.out.print("Multiples of " + number + " below 100: ");
            for (int value = 99; value >= 1; value--) {
                if (value % number == 0) {
                    System.out.print(value + " ");
                }
            }
            System.out.println();
        } else {
            System.out.println("The number must be positive and less than 100.");
        }

        scanner.close();
    }
}
