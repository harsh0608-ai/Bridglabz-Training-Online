import java.util.Scanner;

public class StudentGradeCalculator {
    private static final double MAX_MARKS_PER_SUBJECT = 100.0;
    private static final double SUBJECT_COUNT = 3.0;
    private static final double GRADE_A_MINIMUM = 80.0;
    private static final double GRADE_B_MINIMUM = 70.0;
    private static final double GRADE_C_MINIMUM = 60.0;
    private static final double GRADE_D_MINIMUM = 50.0;
    private static final double GRADE_E_MINIMUM = 40.0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Physics marks: ");
        double physicsMarks = scanner.nextDouble();
        System.out.print("Enter Chemistry marks: ");
        double chemistryMarks = scanner.nextDouble();
        System.out.print("Enter Mathematics marks: ");
        double mathematicsMarks = scanner.nextDouble();

        boolean marksAreValid = physicsMarks >= 0 && physicsMarks <= MAX_MARKS_PER_SUBJECT
                && chemistryMarks >= 0 && chemistryMarks <= MAX_MARKS_PER_SUBJECT
                && mathematicsMarks >= 0 && mathematicsMarks <= MAX_MARKS_PER_SUBJECT;

        if (marksAreValid) {
            double averageMarks = (physicsMarks + chemistryMarks + mathematicsMarks) / SUBJECT_COUNT;
            String grade;
            String remarks;

            if (averageMarks >= GRADE_A_MINIMUM) {
                grade = "A";
                remarks = "Level 4, above agency-normalized standards";
            } else if (averageMarks >= GRADE_B_MINIMUM) {
                grade = "B";
                remarks = "Level 3, at agency-normalized standards";
            } else if (averageMarks >= GRADE_C_MINIMUM) {
                grade = "C";
                remarks = "Level 2, below but approaching agency-normalized standards";
            } else if (averageMarks >= GRADE_D_MINIMUM) {
                grade = "D";
                remarks = "Level 1, well below agency-normalized standards";
            } else if (averageMarks >= GRADE_E_MINIMUM) {
                grade = "E";
                remarks = "Level 1-, too below agency-normalized standards";
            } else {
                grade = "R";
                remarks = "Remedial standards";
            }

            System.out.println("Average marks: " + averageMarks + "%");
            System.out.println("Grade: " + grade);
            System.out.println("Remarks: " + remarks);
        } else {
            System.out.println("Each subject's marks must be between 0 and " + MAX_MARKS_PER_SUBJECT + ".");
        }

        scanner.close();
    }
}
