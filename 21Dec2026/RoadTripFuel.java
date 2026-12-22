public class RoadTripFuel  {
    public static void main(String[] args) {
        double distance = 240.0;
        double mileage = 16.0;
        double petrolPrice = 96.0;
        int friends = 4;

        double fuel = distance / mileage;
        double totalCost = fuel * petrolPrice;
        double share = totalCost / friends;

        System.out.printf("Fuel Needed : %.2f L%n", fuel);
        System.out.printf("Total Fuel Cost: Rs %.2f%n", totalCost);
        System.out.printf("Share Per Head : Rs %.2f%n", share);
    }
}