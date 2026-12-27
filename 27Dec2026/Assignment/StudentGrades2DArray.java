import java.util.Scanner;

public class StudentGrades2DArray {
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

        double[][] marks = new double[number][3];
        double[] percentages = new double[number];
        String[] grades = new String[number];

        for (int i = 0; i < number; i++) {
            while (true) {
                System.out.print("Enter Physics, Chemistry and Mathematics marks for student "
                        + (i + 1) + ": ");
                double physics = scanner.nextDouble();
                double chemistry = scanner.nextDouble();
                double mathematics = scanner.nextDouble();
                if (physics < 0 || physics > 100 || chemistry < 0 || chemistry > 100
                        || mathematics < 0 || mathematics > 100) {
                    System.out.println("Marks must be between 0 and 100. Enter again.");
                    continue;
                }

                marks[i][0] = physics;
                marks[i][1] = chemistry;
                marks[i][2] = mathematics;
                break;
            }

            percentages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3;
            grades[i] = grade(percentages[i]);
        }

        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1) + ": Physics=" + marks[i][0]
                    + ", Chemistry=" + marks[i][1] + ", Mathematics=" + marks[i][2]
                    + ", Percentage=" + percentages[i] + ", Grade=" + grades[i]);
        }
    }
}
