class Vehicle {
    String type;
    String registration;
    int mileage;

    Vehicle(String type, String registration, int mileage) {
        this.type = type;
        this.registration = registration;
        this.mileage = mileage;
    }
}

public class FleetTracker {
    public static void main(String[] args) {

        Vehicle[] fleet = {
                new Vehicle("Bus", "MH-01", 45000),
                new Vehicle("Truck", "GJ-02", 18000),
                new Vehicle("Bus", "KA-03", 32000)
        };

        int buses = 0;
        int trucks = 0;

        for (Vehicle v : fleet) {
            if (v.type.equals("Bus")) {
                buses++;
            } else if (v.type.equals("Truck")) {
                trucks++;
            }
        }

        for (int i = 0; i < fleet.length - 1; i++) {
            for (int j = 0; j < fleet.length - i - 1; j++) {

                if (fleet[j].mileage > fleet[j + 1].mileage) {
                    Vehicle temp = fleet[j];
                    fleet[j] = fleet[j + 1];
                    fleet[j + 1] = temp;
                }
            }
        }

        System.out.println("Fleet Counts -> Buses: " + buses
                + " | Trucks: " + trucks);

        System.out.println("Ordered by Mileage:");

        for (int i = 0; i < fleet.length; i++) {
            System.out.println((i + 1) + ". [" + fleet[i].registration
                    + "] " + fleet[i].mileage + " km");
        }
    }
}