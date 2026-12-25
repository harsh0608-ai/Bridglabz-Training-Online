public class EarthVolume {
    public static void main(String[] args) {
        double earthRadiusKilometers = 6378;
        double kilometersPerMile = 1.6;
        double pi = Math.PI;
        double radiusMiles = earthRadiusKilometers / kilometersPerMile;
        double volumeCubicKilometers = 4.0 / 3.0 * pi
                * earthRadiusKilometers * earthRadiusKilometers * earthRadiusKilometers;
        double volumeCubicMiles = 4.0 / 3.0 * pi * radiusMiles * radiusMiles * radiusMiles;

        System.out.println("The volume of earth in cubic kilometers is " + volumeCubicKilometers
                + " and cubic miles is " + volumeCubicMiles);
    }
}
