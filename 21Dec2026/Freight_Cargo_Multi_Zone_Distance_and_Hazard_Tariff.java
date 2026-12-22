import java.util.Scanner;
public class Freight_Cargo_Multi_Zone_Distance_and_Hazard_Tariff {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the zone (N/S/E/W): ");
        char zone = scanner.next().charAt(0);
        System.out.print("Enter the weight: ");
        double weight = scanner.nextDouble();
        System.out.print("Is the cargo hazardous?: ");
        boolean hazardous = scanner.nextBoolean();
        System.out.print("Is it a priority shipment?: ");
        boolean priority = scanner.nextBoolean();

        double rate = 0;


        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid Zone");
                return;
        }

        double baseCharge = weight * rate;
        double heavyFee = 0;
        double hazardFee = 0;


        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        if (hazardous) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if (priority) {
            total = total * 1.25;
        }


        System.out.println("Zone Base Charge : Rs " +  baseCharge);
        System.out.println("Heavy Fee (10%%) : Rs " +  heavyFee);
        System.out.println("Hazard Escort Fee : Rs " +  hazardFee);
        System.out.println("Priority Total : Rs " + total);
    }

}
