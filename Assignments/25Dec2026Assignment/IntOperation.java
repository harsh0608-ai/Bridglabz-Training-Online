import java.util.Scanner;

public class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        int additionAndMultiplication = a + b * c;
        int multiplicationAndAddition = a * b + c;
        int additionAndDivision = c + a / b;
        int modulusAndAddition = a % b + c;

        System.out.println("The results of Int Operations are " + additionAndMultiplication + ", "
                + multiplicationAndAddition + ", " + additionAndDivision + ", and " + modulusAndAddition);
        input.close();
    }
}
