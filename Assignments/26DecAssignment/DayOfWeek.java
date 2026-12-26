import java.time.DateTimeException;
import java.time.LocalDate;

public class DayOfWeek {
    private static final int EXPECTED_ARGUMENT_COUNT = 3;
    private static final int MONTH_ARGUMENT_INDEX = 0;
    private static final int DAY_ARGUMENT_INDEX = 1;
    private static final int YEAR_ARGUMENT_INDEX = 2;
    private static final int MONTHS_PER_YEAR = 12;
    private static final int MONTH_SHIFT = 14;
    private static final int MONTH_ADJUSTMENT = 2;
    private static final int DAYS_PER_MONTH_CYCLE = 31;
    private static final int MONTH_CYCLE_DIVISOR = 12;
    private static final int DAYS_PER_WEEK = 7;

    public static void main(String[] args) {
        if (args.length != EXPECTED_ARGUMENT_COUNT) {
            System.out.println("Usage: java DayOfWeek <month> <day> <year>");
            return;
        }

        int month;
        int day;
        int year;

        try {
            month = Integer.parseInt(args[MONTH_ARGUMENT_INDEX]);
            day = Integer.parseInt(args[DAY_ARGUMENT_INDEX]);
            year = Integer.parseInt(args[YEAR_ARGUMENT_INDEX]);
        } catch (NumberFormatException exception) {
            System.out.println("Month, day, and year must be integers.");
            return;
        }

        try {
            LocalDate.of(year, month, day);
        } catch (DateTimeException exception) {
            System.out.println("The date is not valid.");
            return;
        }

        int yearAdjustedForJanuaryAndFebruary = year - (MONTH_SHIFT - month) / MONTHS_PER_YEAR;
        int yearCorrection = yearAdjustedForJanuaryAndFebruary
                + yearAdjustedForJanuaryAndFebruary / 4
                - yearAdjustedForJanuaryAndFebruary / 100
                + yearAdjustedForJanuaryAndFebruary / 400;
        int adjustedMonth = month + MONTHS_PER_YEAR * ((MONTH_SHIFT - month) / MONTHS_PER_YEAR)
                - MONTH_ADJUSTMENT;
        int dayIndex = (day + yearCorrection + DAYS_PER_MONTH_CYCLE * adjustedMonth / MONTH_CYCLE_DIVISOR)
                % DAYS_PER_WEEK;
        String[] dayNames = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};

        System.out.println("Day index: " + dayIndex);
        System.out.println("Day: " + dayNames[dayIndex]);
    }
}
