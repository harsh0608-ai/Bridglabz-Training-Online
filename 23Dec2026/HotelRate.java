public class HotelRate {
    public static void main(String[] args) {
        char room = 'D';
        int nights = 3;
        boolean peakSeason = true;
        boolean weekend = true;
        boolean breakfast = true;

        double rate = 0;

        switch (room) {
            case 'S':
                rate = 2500;
                break;
            case 'D':
                rate = 4000;
                break;
            case 'U':
                rate = 7000;
                break;
            default:
                System.out.println("Invalid Room Type");
                return;
        }

        if (peakSeason) {
            rate += rate * 0.25;
        }

        if (weekend) {
            rate += 500;
        }

        if (breakfast) {
            rate += 350;
        }

        double total = rate * nights;

        System.out.println("Nightly Rate: Rs " + rate);
        System.out.println("Total night rate: Rs " + total);
    }
}