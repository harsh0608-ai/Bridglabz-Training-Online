import java.util.Scanner;

public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        for (int multiplier = 6; multiplier <= 9; multiplier++) {
            int product = number * multiplier;
            System.out.println(number + " * " + multiplier + " = " + product);
        }

        scanner.close();
    }
}
