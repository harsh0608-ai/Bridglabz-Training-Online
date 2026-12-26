import java.util.Scanner;

public class YoungestAndTallestFriends {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Amar's age and height: ");
        int amarAge = scanner.nextInt();
        double amarHeight = scanner.nextDouble();

        System.out.print("Enter Akbar's age and height: ");
        int akbarAge = scanner.nextInt();
        double akbarHeight = scanner.nextDouble();

        System.out.print("Enter Anthony's age and height: ");
        int anthonyAge = scanner.nextInt();
        double anthonyHeight = scanner.nextDouble();

        int youngestAge = Math.min(amarAge, Math.min(akbarAge, anthonyAge));
        double tallestHeight = Math.max(amarHeight, Math.max(akbarHeight, anthonyHeight));

        System.out.print("Youngest friend(s): ");
        if (amarAge == youngestAge) {
            System.out.print("Amar ");
        }
        if (akbarAge == youngestAge) {
            System.out.print("Akbar ");
        }
        if (anthonyAge == youngestAge) {
            System.out.print("Anthony ");
        }

        System.out.print("\nTallest friend(s): ");
        if (amarHeight == tallestHeight) {
            System.out.print("Amar ");
        }
        if (akbarHeight == tallestHeight) {
            System.out.print("Akbar ");
        }
        if (anthonyHeight == tallestHeight) {
            System.out.print("Anthony ");
        }
        System.out.println();

        scanner.close();
    }
}
