import java.util.Scanner;

public class NaturalSumForComparison {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        if (number > 0) {
            long formulaSum = (long) number * (number + 1L) / 2;
            long loopSum = 0;

            for (int counter = 1; counter <= number; counter++) {
                loopSum += counter;
            }

            System.out.println("Formula sum: " + formulaSum);
            System.out.println("For-loop sum: " + loopSum);
            System.out.println("Both results are correct: " + (formulaSum == loopSum));
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        scanner.close();
    }
}
