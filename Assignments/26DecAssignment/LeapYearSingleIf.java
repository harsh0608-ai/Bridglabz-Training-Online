import java.util.Scanner;

public class LeapYearSingleIf {
    private static final int FIRST_GREGORIAN_YEAR = 1582;
    private static final int FOUR_YEAR_CYCLE = 4;
    private static final int CENTURY_CYCLE = 100;
    private static final int FOUR_CENTURY_CYCLE = 400;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = scanner.nextInt();

        if (year >= FIRST_GREGORIAN_YEAR
                && (year % FOUR_CENTURY_CYCLE == 0
                || (year % FOUR_YEAR_CYCLE == 0 && year % CENTURY_CYCLE != 0))) {
            System.out.println(year + " is a leap year.");
        } else if (year < FIRST_GREGORIAN_YEAR) {
            System.out.println("Year must be " + FIRST_GREGORIAN_YEAR + " or later.");
        } else {
            System.out.println(year + " is not a leap year.");
        }

        scanner.close();
    }
}
