import java.util.Scanner;

public class EmployeeBonusSalary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] salary = new double[10];
        double[] yearsOfService = new double[10];
        double[] bonus = new double[10];
        double[] newSalary = new double[10];
        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        for (int i = 0; i < salary.length; i++) {
            while (true) {
                System.out.print("Enter salary and years of service for employee " + (i + 1) + ": ");
                double enteredSalary = scanner.nextDouble();
                double enteredYears = scanner.nextDouble();
                if (enteredSalary <= 0 || enteredYears < 0) {
                    System.out.println("Invalid input. Enter the values again.");
                    continue;
                }

                salary[i] = enteredSalary;
                yearsOfService[i] = enteredYears;
                break;
            }

            double bonusRate = yearsOfService[i] > 5 ? 0.05 : 0.02;
            bonus[i] = salary[i] * bonusRate;
            newSalary[i] = salary[i] + bonus[i];
            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }

        for (int i = 0; i < salary.length; i++) {
            System.out.println("Employee " + (i + 1) + ": old salary=" + salary[i]
                    + ", bonus=" + bonus[i] + ", new salary=" + newSalary[i]);
        }

        System.out.println("Zara total bonus payout: " + totalBonus);
        System.out.println("Total old salary: " + totalOldSalary);
        System.out.println("Total new salary: " + totalNewSalary);
    }
}
