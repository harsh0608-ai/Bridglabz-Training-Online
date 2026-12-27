import java.util.Scanner;

public class Factors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = scanner.nextInt();

        if (number < 1) {
            System.out.println("Invalid number");
            return;
        }

        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                if (index == factors.length) {
                    maxFactor *= 2;
                    int[] temporary = new int[maxFactor];
                    for (int j = 0; j < factors.length; j++) {
                        temporary[j] = factors[j];
                    }
                    factors = temporary;
                }
                factors[index] = i;
                index++;
            }
        }

        System.out.print("Factors: ");
        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }
        System.out.println();
    }
}
