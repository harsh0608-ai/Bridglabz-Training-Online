import java.util.Scanner;

public class BMICalculatorArrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of people: ");
        int number = scanner.nextInt();
        if (number < 1) {
            System.out.println("Invalid number");
            return;
        }

        double[] weights = new double[number];
        double[] heights = new double[number];
        double[] bmi = new double[number];
        String[] weightStatus = new String[number];

        for (int i = 0; i < number; i++) {
            while (true) {
                System.out.print("Enter weight in kg and height in meters for person " + (i + 1) + ": ");
                double weight = scanner.nextDouble();
                double height = scanner.nextDouble();
                if (weight <= 0 || height <= 0) {
                    System.out.println("Enter positive weight and height.");
                    continue;
                }

                weights[i] = weight;
                heights[i] = height;
                break;
            }

            bmi[i] = weights[i] / (heights[i] * heights[i]);
            if (bmi[i] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmi[i] < 25) {
                weightStatus[i] = "Normal";
            } else if (bmi[i] < 30) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1) + ": height=" + heights[i]
                    + ", weight=" + weights[i] + ", BMI=" + bmi[i]
                    + ", status=" + weightStatus[i]);
        }
    }
}
