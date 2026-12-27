import java.util.Scanner;

public class BMICalculator2DArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of people: ");
        int number = scanner.nextInt();
        if (number < 1) {
            System.out.println("Invalid number");
            return;
        }

        double[][] personData = new double[number][3];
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

                personData[i][0] = weight;
                personData[i][1] = height;
                break;
            }

            personData[i][2] = personData[i][0] / (personData[i][1] * personData[i][1]);
            double bmi = personData[i][2];
            if (bmi < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmi < 25) {
                weightStatus[i] = "Normal";
            } else if (bmi < 30) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1) + ": height=" + personData[i][1]
                    + ", weight=" + personData[i][0] + ", BMI=" + personData[i][2]
                    + ", status=" + weightStatus[i]);
        }
    }
}
