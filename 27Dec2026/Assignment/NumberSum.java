import java.util.Scanner;

public class NumberSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;

        while (true) {
            if (index == numbers.length) {
                break;
            }

            System.out.print("Enter a number (zero or negative to stop): ");
            double number = scanner.nextDouble();
            if (number <= 0) {
                break;
            }

            numbers[index] = number;
            index++;
        }

        System.out.print("Numbers: ");
        for (int i = 0; i < index; i++) {
            total += numbers[i];
            System.out.print(numbers[i]);
            if (i < index - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
        System.out.println("Total: " + total);
    }
}
