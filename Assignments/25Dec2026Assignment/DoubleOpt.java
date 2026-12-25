import java.util.Scanner;

public class DoubleOpt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        double additionAndMultiplication = a + b * c;
        double multiplicationAndAddition = a * b + c;
        double additionAndDivision = c + a / b;
        double modulusAndAddition = a % b + c;

        System.out.println("The results of Double Operations are " + additionAndMultiplication + ", "
                + multiplicationAndAddition + ", " + additionAndDivision + ", and " + modulusAndAddition);
        input.close();
    }
}
