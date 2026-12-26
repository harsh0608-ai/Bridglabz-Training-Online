import java.util.Scanner;

public class OddEvenNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            for (int currentNumber = 1; currentNumber <= number; currentNumber++) {
                if (currentNumber % 2 == 0) {
                    System.out.println(currentNumber + " is even.");
                } else {
                    System.out.println(currentNumber + " is odd.");
                }
            }
        } else {
            System.out.println("The number must be a positive integer.");
        }

        scanner.close();
    }
}
