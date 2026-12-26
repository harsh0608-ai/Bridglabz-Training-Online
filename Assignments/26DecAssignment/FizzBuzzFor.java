import java.util.Scanner;

public class FizzBuzzFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            for (int currentNumber = 1; currentNumber <= number; currentNumber++) {
                if (currentNumber % 3 == 0 && currentNumber % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (currentNumber % 3 == 0) {
                    System.out.println("Fizz");
                } else if (currentNumber % 5 == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(currentNumber);
                }
            }
        } else {
            System.out.println("The number must be a positive integer.");
        }

        scanner.close();
    }
}
