import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int temporaryNumber = number1;
        number1 = number2;
        number2 = temporaryNumber;

        System.out.println("The swapped numbers are " + number1 + " and " + number2);
        input.close();
    }
}
