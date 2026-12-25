import java.util.Scanner;

public class TravelComputationInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String name = input.next();
        String fromCity = input.next();
        String viaCity = input.next();
        String toCity = input.next();
        double distanceFromToVia = input.nextDouble();
        double distanceViaToFinalCity = input.nextDouble();
        int hoursFromToVia = input.nextInt();
        int minutesFromToVia = input.nextInt();
        int hoursViaToFinalCity = input.nextInt();
        int minutesViaToFinalCity = input.nextInt();
        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int timeFromToVia = hoursFromToVia * 60 + minutesFromToVia;
        int timeViaToFinalCity = hoursViaToFinalCity * 60 + minutesViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name + " from " + fromCity + " to " + toCity
                + " via " + viaCity + " is " + totalDistance + " miles and the Total Time taken is "
                + totalTime + " minutes");
        input.close();
    }
}
