import java.util.Scanner;

public class StudentGradesArrays {
    private static String grade(double percentage) {
        if (percentage >= 80) {
            return "A - Level 4, above agency-normalized standards";
        } else if (percentage >= 70) {
            return "B - Level 3, at agency-normalized standards";
        } else if (percentage >= 60) {
            return "C - Level 2, below but approaching agency-normalized standards";
        } else if (percentage >= 50) {
            return "D - Level 1, well below agency-normalized standards";
        } else if (percentage >= 40) {
            return "E - Level 1-, too below agency-normalized standards";
        }
        return "R - Remedial standards";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int number = scanner.nextInt();
        if (number < 1) {
            System.out.println("Invalid number");
            return;
        }

        double[] physics = new double[number];
        double[] chemistry = new double[number];
        double[] mathematics = new double[number];
        double[] percentages = new double[number];
        String[] grades = new String[number];

        for (int i = 0; i < number; i++) {
            while (true) {
                System.out.print("Enter Physics, Chemistry and Mathematics marks for student "
                        + (i + 1) + ": ");
                double p = scanner.nextDouble();
                double c = scanner.nextDouble();
                double m = scanner.nextDouble();
                if (p < 0 || p > 100 || c < 0 || c > 100 || m < 0 || m > 100) {
                    System.out.println("Marks must be between 0 and 100. Enter again.");
                    continue;
                }

                physics[i] = p;
                chemistry[i] = c;
                mathematics[i] = m;
                break;
            }

            percentages[i] = (physics[i] + chemistry[i] + mathematics[i]) / 3;
            grades[i] = grade(percentages[i]);
        }

        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1) + ": Physics=" + physics[i]
                    + ", Chemistry=" + chemistry[i] + ", Mathematics=" + mathematics[i]
                    + ", Percentage=" + percentages[i] + ", Grade=" + grades[i]);
        }
    }
}
