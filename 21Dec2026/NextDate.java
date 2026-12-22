import java.util.Scanner;
public class NextDate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the day: ");
        int day = scanner.nextInt();
        System.out.print("Enter the month: ");
        int month = scanner.nextInt();
        System.out.print("Enter the year: ");
        int year =  scanner.nextInt();

        int daysInMonth;


        boolean leapYear = (year % 400 == 0) ||
                           (year % 4 == 0 && year % 100 != 0);

        switch (month) {
            case 4:
            case 6:
            case 9:
            case 11:
                daysInMonth = 30;
                break;

            case 2:
                daysInMonth = leapYear ? 29 : 28;
                break;

            default:
                daysInMonth = 31;
        }

        day++;

        if (day > daysInMonth) {
            day = 1;
            month++;
        }

        if (month > 12) {
            month = 1;
            year++;
        }

        System.out.printf("Next Date:"+
                          day+"-"+ month+"-"+ year);
    }
}