import java.util.Scanner;

public class BMICalculator {
    private static final double CENTIMETERS_PER_METER = 100.0;
    private static final double UNDERWEIGHT_MAXIMUM_BMI = 18.5;
    private static final double NORMAL_WEIGHT_MAXIMUM_BMI = 25.0;
    private static final double OVERWEIGHT_MAXIMUM_BMI = 30.0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter weight in kilograms: ");
        double weightInKilograms = scanner.nextDouble();
        System.out.print("Enter height in centimeters: ");
        double heightInCentimeters = scanner.nextDouble();

        if (weightInKilograms > 0 && heightInCentimeters > 0) {
            double heightInMeters = heightInCentimeters / CENTIMETERS_PER_METER;
            double bmi = weightInKilograms / (heightInMeters * heightInMeters);
            String weightStatus;

            if (bmi < UNDERWEIGHT_MAXIMUM_BMI) {
                weightStatus = "Underweight";
            } else if (bmi < NORMAL_WEIGHT_MAXIMUM_BMI) {
                weightStatus = "Normal weight";
            } else if (bmi < OVERWEIGHT_MAXIMUM_BMI) {
                weightStatus = "Overweight";
            } else {
                weightStatus = "Obese";
            }

            System.out.println("BMI: " + bmi);
            System.out.println("Weight status: " + weightStatus);
        } else {
            System.out.println("Weight and height must be greater than zero.");
        }

        scanner.close();
    }
}
