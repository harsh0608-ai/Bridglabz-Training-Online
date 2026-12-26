import java.util.Scanner;

public class CountdownFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the countdown starting number: ");
        int startingNumber = scanner.nextInt();

        for (int counter = startingNumber; counter >= 1; counter--) {
            System.out.println(counter);
        }

        scanner.close();
    }
}
