import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = scanner.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = scanner.nextInt();
        double bonus = yearsOfService > 5 ? salary * 0.05 : 0.0;

        System.out.println("Bonus amount: " + bonus);
        scanner.close();
    }
}
