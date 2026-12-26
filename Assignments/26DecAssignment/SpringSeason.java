public class SpringSeason {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java SpringSeason <month> <day>");
            return;
        }

        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        int daysInMonth;

        switch (month) {
            case 2:
                daysInMonth = 29;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                daysInMonth = 30;
                break;
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                daysInMonth = 31;
                break;
            default:
                daysInMonth = 0;
        }

        boolean isValidDate = day >= 1 && day <= daysInMonth;
        boolean isSpring = isValidDate
                && ((month == 3 && day >= 20)
                || month == 4
                || month == 5
                || (month == 6 && day <= 20));

        if (isSpring) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
