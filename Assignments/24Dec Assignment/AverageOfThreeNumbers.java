import java.util.Scanner;

public class AverageOfThreeNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double first = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double second = scanner.nextDouble();

        System.out.print("Enter third number: ");
        double third = scanner.nextDouble();

        double average = (first + second + third) / 3;
        System.out.println("Average: " + average);

        scanner.close();
    }
}
